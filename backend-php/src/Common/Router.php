<?php

namespace KajKothay\Common;

use KajKothay\Security\JwtHandler;

class Router {
    private array $routes = [];

    public function addRoute(string $method, string $path, callable $handler, bool $authRequired = false): void {
        $this->routes[] = [
            'method'       => strtoupper($method),
            'path'         => $path,
            'handler'      => $handler,
            'authRequired' => $authRequired
        ];
    }

    public function dispatch(string $requestMethod, string $requestUri): void {
        $parsedUrl = parse_url($requestUri);
        $path = rtrim($parsedUrl['path'] ?? '/', '/');

        // Normalize base path prefix if any
        if (str_starts_with($path, '/backend-php/public')) {
            $path = substr($path, strlen('/backend-php/public'));
        }
        if (empty($path)) {
            $path = '/';
        }

        foreach ($this->routes as $route) {
            if ($route['method'] === strtoupper($requestMethod) && $this->matchPath($route['path'], $path)) {
                $user = null;
                if ($route['authRequired']) {
                    $user = $this->authenticateRequest();
                }

                $body = json_decode(file_get_contents('php://input'), true) ?? $_POST;
                call_user_func($route['handler'], $body, $user);
                return;
            }
        }

        Response::error("Route not found: $requestMethod $path", 404);
    }

    private function matchPath(string $routePath, string $requestPath): bool {
        return rtrim($routePath, '/') === rtrim($requestPath, '/');
    }

    private function authenticateRequest(): array {
        $headers = getallheaders();
        $authHeader = $headers['Authorization'] ?? $headers['authorization'] ?? '';

        if (!str_starts_with($authHeader, 'Bearer ')) {
            Response::error("Unauthorized access: missing or invalid Bearer token", 401);
        }

        $token = substr($authHeader, 7);
        $jwtHandler = new JwtHandler();
        $payload = $jwtHandler->validateToken($token);

        if ($payload === null) {
            Response::error("Unauthorized access: token invalid or expired", 401);
        }

        return $payload;
    }
}
