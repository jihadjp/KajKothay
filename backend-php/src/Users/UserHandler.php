<?php

namespace KajKothay\Users;

use KajKothay\Common\Response;

class UserHandler {
    private UserService $userService;

    public function __construct() {
        $this->userService = new UserService();
    }

    public function getCurrentUser(array $body, ?array $user): void {
        if (!$user || !isset($user['sub'])) {
            Response::error("Unauthorized access", 401);
        }

        try {
            $profile = $this->userService->getUserProfile((int)$user['sub']);
            Response::success($profile);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 404);
        }
    }

    public function updateCurrentUser(array $body, ?array $user): void {
        if (!$user || !isset($user['sub'])) {
            Response::error("Unauthorized access", 401);
        }

        $fullName = trim($body['fullName'] ?? '');
        $email = isset($body['email']) ? trim($body['email']) : null;

        if (empty($fullName)) {
            Response::error("Full name cannot be empty", 400);
        }

        if ($email !== null && !filter_var($email, FILTER_VALIDATE_EMAIL)) {
            Response::error("Invalid email address format", 400);
        }

        try {
            $updatedProfile = $this->userService->updateProfile((int)$user['sub'], $fullName, $email);
            Response::success($updatedProfile, "Profile updated successfully");
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }
}
