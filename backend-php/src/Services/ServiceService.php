<?php

namespace KajKothay\Services;

use KajKothay\Common\Database;
use PDO;

class ServiceService {
    private function getDb(): PDO {
        return Database::getConnection();
    }

    public function getCategories(): array {
        $db = $this->getDb();
        $stmt = $db->query("SELECT id, name_bn, name_en, code, icon FROM service_categories ORDER BY id ASC");
        return $stmt->fetchAll() ?: [];
    }

    public function getServices(string $search = '', ?int $categoryId = null): array {
        $db = $this->getDb();
        $sql = "SELECT s.id, s.category_id, s.code, s.title_bn, s.title_en, s.description_bn, s.description_en, sc.name_bn as category_bn, sc.name_en as category_en
                FROM services s
                LEFT JOIN service_categories sc ON s.category_id = sc.id
                WHERE 1=1";
        $params = [];

        if (!empty($search)) {
            $sql .= " AND (s.title_bn LIKE :search OR s.title_en LIKE :search OR s.description_bn LIKE :search OR s.description_en LIKE :search)";
            $params[':search'] = "%$search%";
        }

        if ($categoryId !== null) {
            $sql .= " AND s.category_id = :category_id";
            $params[':category_id'] = $categoryId;
        }

        $sql .= " ORDER BY s.id DESC";

        $stmt = $db->prepare($sql);
        $stmt->execute($params);
        return $stmt->fetchAll() ?: [];
    }

    public function getServiceById(int $id): ?array {
        $db = $this->getDb();
        $stmt = $db->prepare("SELECT s.*, sc.name_bn as category_bn, sc.name_en as category_en FROM services s LEFT JOIN service_categories sc ON s.category_id = sc.id WHERE s.id = :id");
        $stmt->execute([':id' => $id]);
        $service = $stmt->fetch();

        if (!$service) {
            return null;
        }

        // Fetch requirements
        $reqStmt = $db->prepare("SELECT id, title_bn, title_en, is_mandatory, order_num FROM service_requirements WHERE service_id = :id ORDER BY order_num ASC");
        $reqStmt->execute([':id' => $id]);
        $service['requirements'] = $reqStmt->fetchAll() ?: [];

        // Fetch steps
        $stepStmt = $db->prepare("SELECT id, step_number, title_bn, title_en, description_bn, description_en FROM service_steps WHERE service_id = :id ORDER BY step_number ASC");
        $stepStmt->execute([':id' => $id]);
        $service['steps'] = $stepStmt->fetchAll() ?: [];

        return $service;
    }
}
