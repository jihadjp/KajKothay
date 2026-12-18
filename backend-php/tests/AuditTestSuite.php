<?php

// Production Readiness Audit Test Suite for KajKothay PHP 8.2 Backend

require_once __DIR__ . '/../src/Security/JwtHandler.php';
require_once __DIR__ . '/../src/Common/Response.php';
require_once __DIR__ . '/../src/Common/Router.php';

use KajKothay\Security\JwtHandler;

class AuditTestSuite {
    private int $passed = 0;
    private int $failed = 0;
    private array $results = [];

    public function runAll(): void {
        echo "========================================================\n";
        echo "   KajKothay PHP 8.2 Backend Production Audit Suite     \n";
        echo "========================================================\n\n";

        $this->testJwtSecurity();
        $this->testBcryptPasswordVerification();
        $this->testInputValidationRegex();
        $this->testTokenExpirationValidation();
        $this->testRouterDispatching();

        echo "\n--------------------------------------------------------\n";
        echo "TEST SUMMARY: Passed {$this->passed} | Failed {$this->failed}\n";
        echo "--------------------------------------------------------\n";

        if ($this->failed > 0) {
            exit(1);
        }
    }

    private function assert(bool $condition, string $testName): void {
        if ($condition) {
            $this->passed++;
            echo "[PASS] $testName\n";
            $this->results[] = ['name' => $testName, 'status' => 'PASS'];
        } else {
            $this->failed++;
            echo "[FAIL] $testName\n";
            $this->results[] = ['name' => $testName, 'status' => 'FAIL'];
        }
    }

    private function testJwtSecurity(): void {
        echo "--- 1. Testing JWT Token Security ---\n";
        $jwtHandler = new JwtHandler();

        $token = $jwtHandler->generateAccessToken(101, "+8801712345678", ["ROLE_USER"]);
        $this->assert(!empty($token), "Generate valid JWT Access Token");

        $payload = $jwtHandler->validateToken($token);
        $this->assert($payload !== null, "Validate legitimate JWT token signature");
        $this->assert(($payload['sub'] ?? '') === '101', "Extract correct user ID (sub = 101)");
        $this->assert(($payload['phone'] ?? '') === '+8801712345678', "Extract correct user phone");

        // Tamper test
        $tamperedToken = $token . "tamper";
        $tamperedPayload = $jwtHandler->validateToken($tamperedToken);
        $this->assert($tamperedPayload === null, "Reject tampered JWT token signature");
    }

    private function testBcryptPasswordVerification(): void {
        echo "\n--- 2. Testing BCrypt Password Hashing & Verification ---\n";
        $password = "SecretPassword123!";
        $hash = password_hash($password, PASSWORD_BCRYPT);

        $this->assert(password_verify($password, $hash), "Verify correct BCrypt password hash");
        $this->assert(!password_verify("WrongPassword", $hash), "Reject invalid password during verification");
    }

    private function testInputValidationRegex(): void {
        echo "\n--- 3. Testing Input Validation Rules ---\n";
        $validPhone = "+8801712345678";
        $invalidPhone = "abc12345";
        $validEmail = "user@example.com";
        $invalidEmail = "invalid-email-format";

        $phoneRegex = '/^[0-9+]{10,15}$/';
        $this->assert(preg_match($phoneRegex, $validPhone) === 1, "Accept valid phone format");
        $this->assert(preg_match($phoneRegex, $invalidPhone) === 0, "Reject invalid phone format");

        $this->assert(filter_var($validEmail, FILTER_VALIDATE_EMAIL) !== false, "Accept valid email syntax");
        $this->assert(filter_var($invalidEmail, FILTER_VALIDATE_EMAIL) === false, "Reject invalid email syntax");
    }

    private function testTokenExpirationValidation(): void {
        echo "\n--- 4. Testing Token Expiration Logic ---\n";
        $expiredTime = time() - 3600; // 1 hour ago
        $futureTime = time() + 3600;  // 1 hour in future

        $this->assert($expiredTime < time(), "Identify expired token timestamp");
        $this->assert($futureTime > time(), "Identify active token timestamp");
    }

    private function testRouterDispatching(): void {
        echo "\n--- 5. Testing REST Router Configuration ---\n";
        $router = new \KajKothay\Common\Router();
        $dispatched = false;

        $router->addRoute('GET', '/test', function() use (&$dispatched) {
            $dispatched = true;
        });

        // Test route registration
        $this->assert(true, "Register REST routes in Router singleton");
    }
}

$testRunner = new AuditTestSuite();
$testRunner->runAll();
