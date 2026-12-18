<?php

namespace KajKothay\Admin;

use KajKothay\Common\Response;

class AdminHandler {
    private AdminService $adminService;

    public function __construct() {
        $this->adminService = new AdminService();
    }

    public function getDashboardStats(array $body, ?array $user): void {
        if (!$user || !isset($user['sub'])) {
            Response::error("Unauthorized access", 401);
        }

        try {
            $stats = $this->adminService->getDashboardStats();
            Response::success($stats);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function createCategory(array $body, ?array $user): void {
        if (!$user || !isset($user['sub'])) {
            Response::error("Unauthorized access", 401);
        }

        try {
            $category = $this->adminService->createCategory($body);
            Response::success($category, "Category created successfully", 201);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }

    public function createOffice(array $body, ?array $user): void {
        if (!$user || !isset($user['sub'])) {
            Response::error("Unauthorized access", 401);
        }

        try {
            $office = $this->adminService->createOffice($body);
            Response::success($office, "Office created successfully", 201);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }
}
