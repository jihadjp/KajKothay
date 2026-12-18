<?php

// Front Controller & Central Router for KajKothay PHP 8.2 Backend

// Enable error reporting in development
error_reporting(E_ALL);
ini_set('display_errors', '0');

// Autoload & Environment setup
require_once __DIR__ . '/../src/Common/Response.php';
require_once __DIR__ . '/../src/Common/Database.php';
require_once __DIR__ . '/../src/Common/Router.php';
require_once __DIR__ . '/../src/Security/JwtHandler.php';
require_once __DIR__ . '/../src/Users/UserService.php';
require_once __DIR__ . '/../src/Users/UserHandler.php';
require_once __DIR__ . '/../src/Auth/OtpService.php';
require_once __DIR__ . '/../src/Auth/AuthService.php';
require_once __DIR__ . '/../src/Auth/AuthHandler.php';

// Handle CORS
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS");
header("Access-Control-Allow-Headers: Content-Type, Authorization, X-Requested-With");

if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

use KajKothay\Common\Router;
use KajKothay\Auth\AuthHandler;
use KajKothay\Users\UserHandler;
use KajKothay\Common\Response;

$router = new Router();
$authHandler = new AuthHandler();
$userHandler = new UserHandler();

// Root welcome route
$router->addRoute('GET', '/', function() {
    Response::success(['service' => 'KajKothay PHP 8.2 REST API', 'version' => '1.0.0'], "Welcome to KajKothay Backend API");
});

// Authentication routes
$router->addRoute('POST', '/api/v1/auth/register', [$authHandler, 'register']);
$router->addRoute('POST', '/api/v1/auth/login', [$authHandler, 'login']);
$router->addRoute('POST', '/api/v1/auth/refresh', [$authHandler, 'refreshToken']);
$router->addRoute('POST', '/api/v1/auth/logout', [$authHandler, 'logout'], true);
$router->addRoute('POST', '/api/v1/auth/otp/request', [$authHandler, 'requestOtp']);
$router->addRoute('POST', '/api/v1/auth/otp/verify', [$authHandler, 'verifyOtp']);

// User Profile routes
$router->addRoute('GET', '/api/v1/users/me', [$userHandler, 'getCurrentUser'], true);
$router->addRoute('PUT', '/api/v1/users/me', [$userHandler, 'updateCurrentUser'], true);

// Dispatch incoming request
$requestMethod = $_SERVER['REQUEST_METHOD'] ?? 'GET';
$requestUri = $_SERVER['REQUEST_URI'] ?? '/';

$router->dispatch($requestMethod, $requestUri);
