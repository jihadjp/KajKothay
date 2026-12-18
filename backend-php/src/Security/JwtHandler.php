<?php

namespace KajKothay\Security;

class JwtHandler {
    private string $secret;
    private int $accessExpiration;

    public function __construct() {
        $this->secret = $_ENV['JWT_SECRET'] ?? '404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970';
        $this->accessExpiration = (int)($_ENV['JWT_ACCESS_EXPIRATION'] ?? 86400);
    }

    public function generateAccessToken(int|string $userId, string $phone, array $roles): string {
        $now = time();
        $payload = [
            'sub'   => (string)$userId,
            'phone' => $phone,
            'roles' => $roles,
            'iat'   => $now,
            'exp'   => $now + $this->accessExpiration
        ];

        return $this->encode($payload);
    }

    public function validateToken(string $token): ?array {
        $payload = $this->decode($token);
        if ($payload === null) {
            return null;
        }

        if (isset($payload['exp']) && $payload['exp'] < time()) {
            return null;
        }

        return $payload;
    }

    private function encode(array $payload): string {
        $header = json_encode(['typ' => 'JWT', 'alg' => 'HS256']);
        $base64UrlHeader = $this->base64UrlEncode($header);
        $base64UrlPayload = $this->base64UrlEncode(json_encode($payload));

        $signature = hash_hmac('sha256', "$base64UrlHeader.$base64UrlPayload", $this->secret, true);
        $base64UrlSignature = $this->base64UrlEncode($signature);

        return "$base64UrlHeader.$base64UrlPayload.$base64UrlSignature";
    }

    private function decode(string $jwt): ?array {
        $parts = explode('.', $jwt);
        if (count($parts) !== 3) {
            return null;
        }

        [$base64UrlHeader, $base64UrlPayload, $base64UrlSignature] = $parts;

        $signature = $this->base64UrlEncode(
            hash_hmac('sha256', "$base64UrlHeader.$base64UrlPayload", $this->secret, true)
        );

        if (!hash_equals($signature, $base64UrlSignature)) {
            return null;
        }

        $payload = json_decode($this->base64UrlDecode($base64UrlPayload), true);
        return is_array($payload) ? $payload : null;
    }

    private function base64UrlEncode(string $data): string {
        return rtrim(strtr(base64_encode($data), '+/', '-_'), '=');
    }

    private function base64UrlDecode(string $data): string {
        return base64_decode(strtr($data, '-_', '+/') . str_repeat('=', (4 - strlen($data) % 4) % 4));
    }
}
