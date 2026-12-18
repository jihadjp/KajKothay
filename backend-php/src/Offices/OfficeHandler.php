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

        try {
            $offices = $this->officeService->getOffices($divisionId, $districtId);
            Response::success($offices);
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
}
