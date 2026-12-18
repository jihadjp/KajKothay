<?php

namespace KajKothay\Common;

class Response {
    public static function json(bool $success, string $message, mixed $data = null, int $statusCode = 200): void {
        http_response_code($statusCode);
        header('Content-Type: application/json; charset=utf-8');

        $response = [
            'success'   => $success,
            'message'   => $message,
            'data'      => $data,
            'timestamp' => date('c')
        ];

        echo json_encode($response, JSON_UNESCAPED_UNICODE | JSON_PRETTY_PRINT);
        exit;
    }

    public static function success(mixed $data = null, string $message = "Success", int $statusCode = 200): void {
        self::json(true, $message, $data, $statusCode);
    }

    public static function error(string $message = "Error", int $statusCode = 400): void {
        self::json(false, $message, null, $statusCode);
    }
}
