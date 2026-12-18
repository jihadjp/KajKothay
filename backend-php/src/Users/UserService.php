<?php

namespace KajKothay\Users;

use KajKothay\Common\Database;
use PDO;

class UserService {
    private function getDb(): PDO {
        return Database::getConnection();
    }

    public function getUserProfile(int $userId): array {
        $db = $this->getDb();
        $stmt = $db->prepare("SELECT id, phone, email, full_name, is_verified FROM users WHERE id = :id AND is_active = 1");
        $stmt->execute([':id' => $userId]);
        $user = $stmt->fetch();

        if (!$user) {
            throw new \Exception("User not found");
        }

        // Fetch user roles
        $rolesStmt = $db->prepare("
            SELECT r.name FROM roles r
            JOIN user_roles ur ON r.id = ur.role_id
            WHERE ur.user_id = :user_id
        ");
        $rolesStmt->execute([':user_id' => $userId]);
        $roles = $rolesStmt->fetchAll(PDO::FETCH_COLUMN);

        return [
            'id'         => (int)$user['id'],
            'phone'      => $user['phone'],
            'email'      => $user['email'],
            'fullName'   => $user['full_name'],
            'isVerified' => (bool)$user['is_verified'],
            'roles'      => $roles ?: ['ROLE_USER']
        ];
    }

    public function updateProfile(int $userId, string $fullName, ?string $email): array {
        $db = $this->getDb();
        $stmt = $db->prepare("UPDATE users SET full_name = :full_name, email = :email WHERE id = :id");
        $stmt->execute([
            ':full_name' => $fullName,
            ':email'     => $email,
            ':id'        => $userId
        ]);

        return $this->getUserProfile($userId);
    }
}
