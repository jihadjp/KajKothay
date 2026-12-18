<?php

namespace KajKothay\Offices;

use KajKothay\Common\Response;

class OfficeHandler {
    private OfficeService $officeService;

    public function __construct() {
        $this->officeService = new OfficeService();
    }

    public function getOffices(array $body, ?array $user): void {
        $divisionId = isset($_GET['division_id']) ? (int)$_GET['division_id'] : null;
        $districtId = isset($_GET['district_id']) ? (int)$_GET['district_id'] : null;
        $upazilaId = isset($_GET['upazila_id']) ? (int)$_GET['upazila_id'] : null;

        try {
            $offices = $this->officeService->getOffices($divisionId, $districtId, $upazilaId);
            Response::success($offices);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function getOfficeById(array $body, ?array $user): void {
        $id = isset($_GET['id']) ? (int)$_GET['id'] : 0;
        if ($id <= 0) {
            Response::error("Invalid office ID", 400);
        }

        try {
            $office = $this->officeService->getOfficeById($id);
            if (!$office) {
                Response::error("Office not found", 404);
            }
            Response::success($office);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function getDivisions(array $body, ?array $user): void {
        try {
            $divisions = $this->officeService->getDivisions();
            Response::success($divisions);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function getDistricts(array $body, ?array $user): void {
        $divisionId = isset($_GET['division_id']) ? (int)$_GET['division_id'] : null;
        try {
            $districts = $this->officeService->getDistricts($divisionId);
            Response::success($districts);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function getUpazilas(array $body, ?array $user): void {
        $districtId = isset($_GET['district_id']) ? (int)$_GET['district_id'] : null;
        try {
            $upazilas = $this->officeService->getUpazilas($districtId);
            Response::success($upazilas);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }
}
