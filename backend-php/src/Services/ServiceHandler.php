<?php

namespace KajKothay\Services;

use KajKothay\Common\Response;

class ServiceHandler {
    private ServiceService $serviceService;

    public function __construct() {
        $this->serviceService = new ServiceService();
    }

    public function getCategories(array $body, ?array $user): void {
        try {
            $categories = $this->serviceService->getCategories();
            Response::success($categories);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function getServices(array $body, ?array $user): void {
        $search = $_GET['search'] ?? '';
        $categoryId = isset($_GET['category_id']) ? (int)$_GET['category_id'] : null;
        $status = $_GET['status'] ?? 'VERIFIED'; // Public API defaults to VERIFIED services

        try {
            $services = $this->serviceService->getServices($search, $categoryId, $status);
            Response::success($services);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function getServiceById(array $body, ?array $user): void {
        $id = isset($_GET['id']) ? (int)$_GET['id'] : 0;
        if ($id <= 0) {
            Response::error("Invalid service ID", 400);
        }

        try {
            $service = $this->serviceService->getServiceById($id);
            if (!$service) {
                Response::error("Service not found", 404);
            }
            Response::success($service);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function createService(array $body, ?array $user): void {
        if (!$user || !isset($user['sub'])) {
            Response::error("Unauthorized access", 401);
        }

        if (empty($body['titleBn']) || empty($body['titleEn'])) {
            Response::error("Bengali and English titles are required", 400);
        }

        try {
            $service = $this->serviceService->createService($body, (int)$user['sub']);
            Response::success($service, "Service created successfully", 201);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }

    public function verifyService(array $body, ?array $user): void {
        if (!$user || !isset($user['sub'])) {
            Response::error("Unauthorized access", 401);
        }

        $serviceId = isset($body['serviceId']) ? (int)$body['serviceId'] : 0;
        $newStatus = trim($body['status'] ?? '');
        $comments = trim($body['comments'] ?? '');

        if ($serviceId <= 0 || empty($newStatus)) {
            Response::error("Service ID and target status are required", 400);
        }

        try {
            $result = $this->serviceService->verifyService($serviceId, (int)$user['sub'], $newStatus, $comments);
            Response::success($result, "Service verification status updated to $newStatus");
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 400);
        }
    }
}
