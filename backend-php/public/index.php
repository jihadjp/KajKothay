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
require_once __DIR__ . '/../src/Services/ServiceService.php';
require_once __DIR__ . '/../src/Services/ServiceHandler.php';
require_once __DIR__ . '/../src/Offices/OfficeService.php';
require_once __DIR__ . '/../src/Offices/OfficeHandler.php';
require_once __DIR__ . '/../src/Admin/AdminService.php';
require_once __DIR__ . '/../src/Admin/AdminHandler.php';
require_once __DIR__ . '/../src/AI/ServiceRetrievalService.php';
require_once __DIR__ . '/../src/AI/SearchService.php';
require_once __DIR__ . '/../src/AI/PromptBuilder.php';
require_once __DIR__ . '/../src/AI/AIService.php';
require_once __DIR__ . '/../src/AI/AIHandler.php';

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
use KajKothay\Services\ServiceHandler;
use KajKothay\Offices\OfficeHandler;
use KajKothay\Admin\AdminHandler;
use KajKothay\AI\AIHandler;
use KajKothay\Common\Response;

$router = new Router();
$authHandler = new AuthHandler();
$userHandler = new UserHandler();
$serviceHandler = new ServiceHandler();
$officeHandler = new OfficeHandler();
$adminHandler = new AdminHandler();
$aiHandler = new AIHandler();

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

// Service Data routes (Public)
$router->addRoute('GET', '/api/v1/categories', [$serviceHandler, 'getCategories']);
$router->addRoute('GET', '/api/v1/services', [$serviceHandler, 'getServices']);
$router->addRoute('GET', '/api/v1/services/detail', [$serviceHandler, 'getServiceById']);

// AI & Smart Search routes (Public)
$router->addRoute('GET', '/api/v1/ai/search', [$aiHandler, 'search']);
$router->addRoute('POST', '/api/v1/ai/chat', [$aiHandler, 'chat']);

// Admin REST routes (Authenticated)
$router->addRoute('GET', '/api/v1/admin/dashboard/stats', [$adminHandler, 'getDashboardStats'], true);
$router->addRoute('POST', '/api/v1/admin/services', [$serviceHandler, 'createService'], true);
$router->addRoute('POST', '/api/v1/admin/services/verify', [$serviceHandler, 'verifyService'], true);
$router->addRoute('POST', '/api/v1/admin/categories', [$adminHandler, 'createCategory'], true);
$router->addRoute('POST', '/api/v1/admin/offices', [$adminHandler, 'createOffice'], true);

// Office Directory & Location routes (Public)
$router->addRoute('GET', '/api/v1/offices', [$officeHandler, 'getOffices']);
$router->addRoute('GET', '/api/v1/offices/detail', [$officeHandler, 'getOfficeById']);
$router->addRoute('GET', '/api/v1/locations/divisions', [$officeHandler, 'getDivisions']);
$router->addRoute('GET', '/api/v1/locations/districts', [$officeHandler, 'getDistricts']);
$router->addRoute('GET', '/api/v1/locations/upazilas', [$officeHandler, 'getUpazilas']);

// Dispatch incoming request
$requestMethod = $_SERVER['REQUEST_METHOD'] ?? 'GET';
$requestUri = $_SERVER['REQUEST_URI'] ?? '/';

$router->dispatch($requestMethod, $requestUri);
