<?php

namespace KajKothay\Offices;

use KajKothay\Common\Database;
use PDO;

class OfficeService {
    private function getDb(): PDO {
        return Database::getConnection();
    }

    public function getOffices(?int $divisionId = null, ?int $districtId = null): array {
        $db = $this->getDb();
        $sql = "SELECT o.id, o.name_bn, o.name_en, o.phone, o.email, o.address_bn, o.address_en, d.name_bn as division_bn, ds.name_bn as district_bn
                FROM offices o
                LEFT JOIN administrative_divisions d ON o.division_id = d.id
                LEFT JOIN districts ds ON o.district_id = ds.id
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

        $sql .= " ORDER BY o.id ASC";

        $stmt = $db->prepare($sql);
        $stmt->execute($params);
        return $stmt->fetchAll() ?: [];
    }

    public function getDivisions(): array {
        $db = $this->getDb();
        $stmt = $db->query("SELECT id, name_bn, name_en, code FROM administrative_divisions ORDER BY id ASC");
        return $stmt->fetchAll() ?: [];
    }
}
