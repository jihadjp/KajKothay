<?php

namespace KajKothay\Auth;

use KajKothay\Common\Database;
use PDO;

class OtpService {
    private function getDb(): PDO {
        return Database::getConnection();
    }

    private function getOtpSecret(): string {
        return $_ENV['OTP_SECRET_KEY'] ?? 'KajKothay_HMAC_SHA256_Server_Side_Secret_Key_9876543210_Prod';
    }

    public function requestOtp(string $phone): array {
        $db = $this->getDb();

        // 1. Resend Cooldown Check (60 seconds)
        $cooldownStmt = $db->prepare(
            "SELECT created_at FROM otp_tokens WHERE phone = :phone AND created_at > NOW() - INTERVAL 60 SECOND ORDER BY created_at DESC LIMIT 1"
        );
        $cooldownStmt->execute([':phone' => $phone]);
        if ($cooldownStmt->fetch()) {
            throw new \Exception("Please wait 60 seconds before requesting a new OTP.");
        }

        $code = (string)rand(100000, 999999);
        $codeHash = hash_hmac('sha256', $code, $this->getOtpSecret());
        $expiryMinutes = (int)($_ENV['OTP_EXPIRATION_MINUTES'] ?? 5);
        $expiryDate = date('Y-m-d H:i:s', strtotime("+$expiryMinutes minutes"));

        $stmt = $db->prepare("INSERT INTO otp_tokens (phone, code_hash, attempts, expiry_date, verified) VALUES (:phone, :code_hash, 0, :expiry, 0)");
        $stmt->execute([
            ':phone'     => $phone,
            ':code_hash' => $codeHash,
            ':expiry'    => $expiryDate
        ]);

        $isDev = ($_ENV['APP_ENV'] ?? 'development') === 'development';

        return [
            'phone'   => $phone,
            'message' => 'OTP sent successfully',
            'devCode' => $isDev ? $code : null
        ];
    }

    public function verifyOtp(string $phone, string $code): bool {
        $db = $this->getDb();
        $stmt = $db->prepare(
            "SELECT * FROM otp_tokens WHERE phone = :phone AND verified = 0 ORDER BY created_at DESC LIMIT 1"
        );
        $stmt->execute([':phone' => $phone]);
        $otpToken = $stmt->fetch();

        if (!$otpToken) {
            throw new \Exception("OTP not found or expired");
        }

        // 2. Max Failed Attempt Limit (5 attempts)
        if (($otpToken['attempts'] ?? 0) >= 5) {
            throw new \Exception("Too many failed attempts. Please request a new OTP.");
        }

        if (strtotime($otpToken['expiry_date']) < time()) {
            throw new \Exception("OTP code has expired");
        }

        $inputHash = hash_hmac('sha256', $code, $this->getOtpSecret());
        if (!hash_equals($otpToken['code_hash'], $inputHash)) {
            // Increment failed attempt counter
            $incStmt = $db->prepare("UPDATE otp_tokens SET attempts = attempts + 1 WHERE id = :id");
            $incStmt->execute([':id' => $otpToken['id']]);

            $remaining = 4 - ($otpToken['attempts'] ?? 0);
            if ($remaining <= 0) {
                throw new \Exception("Too many failed attempts. Please request a new OTP.");
            } else {
                throw new \Exception("Invalid OTP code. $remaining attempts remaining.");
            }
        }

        // Mark OTP verified
        $updateStmt = $db->prepare("UPDATE otp_tokens SET verified = 1 WHERE id = :id");
        $updateStmt->execute([':id' => $otpToken['id']]);

        // Mark User verified if exists
        $userStmt = $db->prepare("UPDATE users SET is_verified = 1 WHERE phone = :phone");
        $userStmt->execute([':phone' => $phone]);

        return true;
    }
}
