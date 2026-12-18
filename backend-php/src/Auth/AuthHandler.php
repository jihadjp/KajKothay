<?php

namespace KajKothay\Auth;

use KajKothay\Common\Response;

class AuthHandler {
    private AuthService $authService;
    private OtpService $otpService;

    public function __construct() {
        $this->authService = new AuthService();
        $this->otpService = new OtpService();
    }

    public function register(array $body): void {
        $phone = trim($body['phone'] ?? '');
        $fullName = trim($body['fullName'] ?? '');
        $password = trim($body['password'] ?? '');

        if (empty($phone) || empty($fullName) || empty($password)) {
            Response::error("Phone, Full Name, and Password are required", 400);
        }

        if (!preg_match('/^[0-9+]{10,15}$/', $phone)) {
            Response::error("Invalid phone number format. Must be 10-15 digits.", 400);
        }

        if (strlen($password) < 6) {
            Response::error("Password must be at least 6 characters long", 400);
        }

        try {
            $result = $this->authService->register($phone, $fullName, $password);
            Response::success($result, "User registered successfully");
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }

    public function login(array $body): void {
        $phone = trim($body['phone'] ?? '');
        $password = trim($body['password'] ?? '');

        if (empty($phone) || empty($password)) {
            Response::error("Phone number and Password are required", 400);
        }

        try {
            $result = $this->authService->login($phone, $password);
            Response::success($result, "Login successful");
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 401);
        }
    }

    public function refreshToken(array $body): void {
        $refreshToken = trim($body['refreshToken'] ?? '');

        if (empty($refreshToken)) {
            Response::error("Refresh token is required", 400);
        }

        try {
            $result = $this->authService->refreshToken($refreshToken);
            Response::success($result, "Token refreshed successfully");
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 401);
        }
    }

    public function logout(array $body, ?array $user): void {
        if ($user && isset($user['sub'])) {
            $this->authService->logout((int)$user['sub']);
        }
        Response::success(null, "Logged out successfully");
    }

    public function requestOtp(array $body): void {
        $phone = trim($body['phone'] ?? '');

        if (empty($phone)) {
            Response::error("Phone number is required", 400);
        }

        if (!preg_match('/^[0-9+]{10,15}$/', $phone)) {
            Response::error("Invalid phone number format. Must be 10-15 digits.", 400);
        }

        try {
            $result = $this->otpService->requestOtp($phone);
            Response::success($result, "OTP requested successfully");
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }

    public function verifyOtp(array $body): void {
        $phone = trim($body['phone'] ?? '');
        $code = trim($body['code'] ?? '');

        if (empty($phone) || empty($code)) {
            Response::error("Phone number and OTP code are required", 400);
        }

        try {
            $result = $this->otpService->verifyOtp($phone, $code);
            Response::success($result, "OTP verified successfully");
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }
}
