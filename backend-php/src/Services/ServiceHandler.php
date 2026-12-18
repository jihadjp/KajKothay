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

        try {
            $services = $this->serviceService->getServices($search, $categoryId);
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
}
