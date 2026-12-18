<?php

namespace KajKothay\Auth;

use KajKothay\Common\Database;
use KajKothay\Security\JwtHandler;
use KajKothay\Users\UserService;
use PDO;

class AuthService {
    private JwtHandler $jwtHandler;
    private UserService $userService;

    public function __construct() {
        $this->jwtHandler = new JwtHandler();
        $this->userService = new UserService();
    }

    private function getDb(): PDO {
        return Database::getConnection();
    }

    public function register(string $phone, string $fullName, string $password): array {
        $db = $this->getDb();

        $db->beginTransaction();
        try {
            $checkStmt = $db->prepare("SELECT id FROM users WHERE phone = :phone");
            $checkStmt->execute([':phone' => $phone]);
            if ($checkStmt->fetch()) {
                throw new \Exception("Phone number already registered");
            }

            $passwordHash = password_hash($password, PASSWORD_BCRYPT);

            $stmt = $db->prepare(
                "INSERT INTO users (phone, password_hash, full_name, is_active, is_verified) VALUES (:phone, :hash, :name, 1, 0)"
            );
            $stmt->execute([
                ':phone' => $phone,
                ':hash'  => $passwordHash,
                ':name'  => $fullName
            ]);

            $userId = (int)$db->lastInsertId();

            // Assign ROLE_USER
            $roleStmt = $db->prepare("SELECT id FROM roles WHERE name = 'ROLE_USER'");
            $roleStmt->execute();
            $role = $roleStmt->fetch();
            if ($role) {
                $userRoleStmt = $db->prepare("INSERT INTO user_roles (user_id, role_id) VALUES (:user_id, :role_id)");
                $userRoleStmt->execute([':user_id' => $userId, ':role_id' => $role['id']]);
            }

            $userProfile = $this->userService->getUserProfile($userId);
            $accessToken = $this->jwtHandler->generateAccessToken($userId, $phone, $userProfile['roles']);
            $refreshToken = $this->createRefreshToken($userId);

            $db->commit();

            return [
                'accessToken'  => $accessToken,
                'refreshToken' => $refreshToken,
                'tokenType'    => 'Bearer',
                'user'         => $userProfile
            ];
        } catch (\Exception $e) {
            if ($db->inTransaction()) {
                $db->rollBack();
            }
            throw $e;
        }
    }

    public function login(string $phone, string $password): array {
        $db = $this->getDb();
        $stmt = $db->prepare("SELECT * FROM users WHERE phone = :phone AND is_active = 1");
        $stmt->execute([':phone' => $phone]);
        $user = $stmt->fetch();

        if (!$user || !password_verify($password, $user['password_hash'])) {
            throw new \Exception("Invalid phone number or password");
        }

        $userId = (int)$user['id'];
        $userProfile = $this->userService->getUserProfile($userId);

        $accessToken = $this->jwtHandler->generateAccessToken($userId, $phone, $userProfile['roles']);
        $refreshToken = $this->createRefreshToken($userId);

        return [
            'accessToken'  => $accessToken,
            'refreshToken' => $refreshToken,
            'tokenType'    => 'Bearer',
            'user'         => $userProfile
        ];
    }

    public function refreshToken(string $tokenStr): array {
        $db = $this->getDb();
        $tokenHash = hash('sha256', $tokenStr);

        $db->beginTransaction();
        try {
            // Locking row for UPDATE to prevent concurrent refresh requests
            $stmt = $db->prepare("SELECT * FROM refresh_tokens WHERE token_hash = :hash FOR UPDATE");
            $stmt->execute([':hash' => $tokenHash]);
            $refreshToken = $stmt->fetch();

            if (!$refreshToken) {
                $db->rollBack();
                throw new \Exception("Refresh token not found");
            }

            // Case 1: Confirmed Token Reuse (Token was already revoked) -> Revoke Token Family
            if ((int)$refreshToken['revoked'] === 1) {
                $familyId = $refreshToken['family_id'];
                $revokeFamilyStmt = $db->prepare("UPDATE refresh_tokens SET revoked = 1 WHERE family_id = :family_id");
                $revokeFamilyStmt->execute([':family_id' => $familyId]);
                $db->commit();
                throw new \Exception("Security breach detected: Reused revoked refresh token. Session family invalidated.");
            }

            // Case 2: Legitimate Expiration -> Delete expired token, DO NOT revoke other device sessions
            if (strtotime($refreshToken['expiry_date']) < time()) {
                $delStmt = $db->prepare("DELETE FROM refresh_tokens WHERE id = :id");
                $delStmt->execute([':id' => $refreshToken['id']]);
                $db->commit();
                throw new \Exception("Refresh token expired");
            }

            $userId = (int)$refreshToken['user_id'];
            $userProfile = $this->userService->getUserProfile($userId);

            $newAccessToken = $this->jwtHandler->generateAccessToken($userId, $userProfile['phone'], $userProfile['roles']);

            // Rotate refresh token within the same family
            $familyId = $refreshToken['family_id'];
            // Mark old token revoked
            $markRevokedStmt = $db->prepare("UPDATE refresh_tokens SET revoked = 1 WHERE id = :id");
            $markRevokedStmt->execute([':id' => $refreshToken['id']]);

            $newRefreshToken = $this->createRefreshToken($userId, $familyId);

            $db->commit();

            return [
                'accessToken'  => $newAccessToken,
                'refreshToken' => $newRefreshToken,
                'tokenType'    => 'Bearer',
                'user'         => $userProfile
            ];
        } catch (\Exception $e) {
            if ($db->inTransaction()) {
                $db->rollBack();
            }
            throw $e;
        }
    }

    public function logout(int $userId): void {
        $db = $this->getDb();
        $stmt = $db->prepare("DELETE FROM refresh_tokens WHERE user_id = :user_id");
        $stmt->execute([':user_id' => $userId]);
    }

    private function createRefreshToken(int $userId, ?string $familyId = null): string {
        $db = $this->getDb();
        $rawToken = bin2hex(random_bytes(32));
        $tokenHash = hash('sha256', $rawToken);
        $family = $familyId ?? bin2hex(random_bytes(16));
        $expirationSeconds = (int)($_ENV['JWT_REFRESH_EXPIRATION'] ?? 604800);
        $expiryDate = date('Y-m-d H:i:s', time() + $expirationSeconds);

        $stmt = $db->prepare("INSERT INTO refresh_tokens (user_id, family_id, token_hash, expiry_date, revoked) VALUES (:user_id, :family_id, :token_hash, :expiry, 0)");
        $stmt->execute([
            ':user_id'    => $userId,
            ':family_id'  => $family,
            ':token_hash' => $tokenHash,
            ':expiry'     => $expiryDate
        ]);

        return $rawToken;
    }
}
