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
            $db->rollBack();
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

        $db->beginTransaction();
        try {
            $stmt = $db->prepare("SELECT * FROM refresh_tokens WHERE token = :token");
            $stmt->execute([':token' => $tokenStr]);
            $refreshToken = $stmt->fetch();

            if (!$refreshToken) {
                throw new \Exception("Refresh token not found");
            }

            // Reuse Detection: If token is revoked or expired, revoke ALL tokens for this user
            if ($refreshToken['revoked'] == 1 || strtotime($refreshToken['expiry_date']) < time()) {
                $revokeAllStmt = $db->prepare("UPDATE refresh_tokens SET revoked = 1 WHERE user_id = :user_id");
                $revokeAllStmt->execute([':user_id' => $refreshToken['user_id']]);
                $db->commit();
                throw new \Exception("Refresh token security breach detected. Token reused or expired. All user sessions invalidated.");
            }

            $userId = (int)$refreshToken['user_id'];
            $userProfile = $this->userService->getUserProfile($userId);

            $newAccessToken = $this->jwtHandler->generateAccessToken($userId, $userProfile['phone'], $userProfile['roles']);

            // Rotate refresh token
            $delStmt = $db->prepare("DELETE FROM refresh_tokens WHERE id = :id");
            $delStmt->execute([':id' => $refreshToken['id']]);
            $newRefreshToken = $this->createRefreshToken($userId);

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

    private function createRefreshToken(int $userId): string {
        $db = $this->getDb();
        $token = bin2hex(random_bytes(32));
        $expirationSeconds = (int)($_ENV['JWT_REFRESH_EXPIRATION'] ?? 604800);
        $expiryDate = date('Y-m-d H:i:s', time() + $expirationSeconds);

        $stmt = $db->prepare("INSERT INTO refresh_tokens (user_id, token, expiry_date, revoked) VALUES (:user_id, :token, :expiry, 0)");
        $stmt->execute([
            ':user_id' => $userId,
            ':token'   => $token,
            ':expiry'  => $expiryDate
        ]);

        return $token;
    }
}
