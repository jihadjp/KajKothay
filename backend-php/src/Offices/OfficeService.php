<?php

namespace KajKothay\Offices;

use KajKothay\Common\Database;
use PDO;

class OfficeService {
    private function getDb(): PDO {
        return Database::getConnection();
    }

    public function getOffices(?int $divisionId = null, ?int $districtId = null, ?int $upazilaId = null): array {
        $db = $this->getDb();
        $sql = "SELECT o.id, o.name_bn, o.name_en, o.phone, o.email, o.address_bn, o.address_en,
                       o.latitude, o.longitude, o.opening_hours_bn, o.opening_hours_en,
                       d.name_bn as division_bn, d.name_en as division_en,
                       ds.name_bn as district_bn, ds.name_en as district_en,
                       u.name_bn as upazila_bn, u.name_en as upazila_en
                FROM offices o
                LEFT JOIN administrative_divisions d ON o.division_id = d.id
                LEFT JOIN districts ds ON o.district_id = ds.id
                LEFT JOIN upazilas u ON o.upazila_id = u.id
                WHERE 1=1";
        $params = [];

        if ($divisionId !== null) {
            $sql .= " AND o.division_id = :division_id";
            $params[':division_id'] = $divisionId;
        }

        if ($districtId !== null) {
            $sql .= " AND o.district_id = :district_id";
            $params[':district_id'] = $districtId;
        }

        if ($upazilaId !== null) {
            $sql .= " AND o.upazila_id = :upazila_id";
            $params[':upazila_id'] = $upazilaId;
        }

        $sql .= " ORDER BY o.id ASC";

        $stmt = $db->prepare($sql);
        $stmt->execute($params);
        return $stmt->fetchAll() ?: [];
    }

    public function getOfficeById(int $id): ?array {
        $db = $this->getDb();
        $stmt = $db->prepare("
            SELECT o.*, d.name_bn as division_bn, ds.name_bn as district_bn, u.name_bn as upazila_bn
            FROM offices o
            LEFT JOIN administrative_divisions d ON o.division_id = d.id
            LEFT JOIN districts ds ON o.district_id = ds.id
            LEFT JOIN upazilas u ON o.upazila_id = u.id
            WHERE o.id = :id
        ");
        $stmt->execute([':id' => $id]);
        $office = $stmt->fetch();

        if (!$office) {
            return null;
        }

        // Fetch supported services
        $srvStmt = $db->prepare("
            SELECT s.id, s.title_bn, s.title_en, s.code
            FROM services s
            JOIN office_services os ON s.id = os.service_id
            WHERE os.office_id = :office_id
        ");
        $srvStmt->execute([':office_id' => $id]);
        $office['supported_services'] = $srvStmt->fetchAll() ?: [];

        return $office;
    }

    public function getDivisions(): array {
        $db = $this->getDb();
        $stmt = $db->query("SELECT id, name_bn, name_en, code FROM administrative_divisions ORDER BY id ASC");
        return $stmt->fetchAll() ?: [];
    }

    public function getDistricts(?int $divisionId = null): array {
        $db = $this->getDb();
        if ($divisionId !== null) {
            $stmt = $db->prepare("SELECT id, division_id, name_bn, name_en, code FROM districts WHERE division_id = :div_id ORDER BY id ASC");
            $stmt->execute([':div_id' => $divisionId]);
        } else {
            $stmt = $db->query("SELECT id, division_id, name_bn, name_en, code FROM districts ORDER BY id ASC");
        }
        return $stmt->fetchAll() ?: [];
    }

    public function getUpazilas(?int $districtId = null): array {
        $db = $this->getDb();
        if ($districtId !== null) {
            $stmt = $db->prepare("SELECT id, district_id, name_bn, name_en, code FROM upazilas WHERE district_id = :dist_id ORDER BY id ASC");
            $stmt->execute([':dist_id' => $districtId]);
        } else {
            $stmt = $db->query("SELECT id, district_id, name_bn, name_en, code FROM upazilas ORDER BY id ASC");
        }
        return $stmt->fetchAll() ?: [];
    }
}
