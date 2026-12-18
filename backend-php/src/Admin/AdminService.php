<?php

namespace KajKothay\Admin;

use KajKothay\Common\Database;
use PDO;

class AdminService {
    private function getDb(): PDO {
        return Database::getConnection();
    }

    public function getDashboardStats(): array {
        $db = $this->getDb();

        // 1. Status counts
        $statusStmt = $db->query("SELECT status, COUNT(*) as count FROM services GROUP BY status");
        $statusCounts = [
            'DRAFT'          => 0,
            'PENDING_REVIEW' => 0,
            'VERIFIED'       => 0,
            'NEEDS_UPDATE'   => 0,
            'REJECTED'       => 0,
            'ARCHIVED'       => 0,
            'TOTAL'          => 0
        ];

        while ($row = $statusStmt->fetch()) {
            $statusCounts[$row['status']] = (int)$row['count'];
            $statusCounts['TOTAL'] += (int)$row['count'];
        }

        // 2. Upcoming review deadlines (next review in 30 days or overdue)
        $deadlineStmt = $db->query("
            SELECT id, code, title_bn, title_en, status, next_review_at
            FROM services
            WHERE status = 'VERIFIED' AND next_review_at IS NOT NULL
            ORDER BY next_review_at ASC
            LIMIT 5
        ");
        $upcomingDeadlines = $deadlineStmt->fetchAll() ?: [];

        // 3. Recently modified services
        $recentStmt = $db->query("
            SELECT s.id, s.code, s.title_bn, s.title_en, s.status, s.updated_at, sc.name_en as category_en
            FROM services s
            LEFT JOIN service_categories sc ON s.category_id = sc.id
            ORDER BY s.updated_at DESC
            LIMIT 5
        ");
        $recentServices = $recentStmt->fetchAll() ?: [];

        // 4. Recent verification audit reviews
        $reviewStmt = $db->query("
            SELECT r.id, r.service_id, s.title_en as service_title, r.previous_status, r.new_status, r.comments, r.created_at, u.full_name as reviewer_name
            FROM service_reviews r
            JOIN services s ON r.service_id = s.id
            JOIN users u ON r.reviewer_id = u.id
            ORDER BY r.created_at DESC
            LIMIT 5
        ");
        $recentActivities = $reviewStmt->fetchAll() ?: [];

        return [
            'statusCounts'      => $statusCounts,
            'upcomingDeadlines' => $upcomingDeadlines,
            'recentServices'    => $recentServices,
            'recentActivities'  => $recentActivities
        ];
    }

    public function createCategory(array $data): array {
        $db = $this->getDb();
        $nameBn = trim($data['nameBn'] ?? '');
        $nameEn = trim($data['nameEn'] ?? '');
        $code = trim($data['code'] ?? '');
        $icon = trim($data['icon'] ?? 'icon_default');

        if (empty($nameBn) || empty($nameEn) || empty($code)) {
            throw new \Exception("Category Bengali name, English name, and code are required");
        }

        $stmt = $db->prepare("INSERT INTO service_categories (name_bn, name_en, code, icon) VALUES (:bn, :en, :code, :icon)");
        $stmt->execute([
            ':bn'   => $nameBn,
            ':en'   => $nameEn,
            ':code' => $code,
            ':icon' => $icon
        ]);

        $id = (int)$db->lastInsertId();
        return [
            'id'      => $id,
            'name_bn' => $nameBn,
            'name_en' => $nameEn,
            'code'    => $code,
            'icon'    => $icon
        ];
    }

    public function createOffice(array $data): array {
        $db = $this->getDb();
        $nameBn = trim($data['nameBn'] ?? '');
        $nameEn = trim($data['nameEn'] ?? '');
        $phone = trim($data['phone'] ?? '');
        $email = trim($data['email'] ?? '');
        $addressBn = trim($data['addressBn'] ?? '');
        $addressEn = trim($data['addressEn'] ?? '');
        $divId = isset($data['divisionId']) ? (int)$data['divisionId'] : null;
        $distId = isset($data['districtId']) ? (int)$data['districtId'] : null;
        $upzId = isset($data['upazilaId']) ? (int)$data['upazilaId'] : null;
        $lat = isset($data['latitude']) ? (float)$data['latitude'] : null;
        $lng = isset($data['longitude']) ? (float)$data['longitude'] : null;
        $hoursBn = trim($data['openingHoursBn'] ?? 'রবি-বৃহস্পতিবার: সকাল ৯:০০ - বিকাল ৪:০০');
        $hoursEn = trim($data['openingHoursEn'] ?? 'Sun-Thu: 9:00 AM - 4:00 PM');

        if (empty($nameBn) || empty($nameEn)) {
            throw new \Exception("Office Bengali and English names are required");
        }

        $stmt = $db->prepare("
            INSERT INTO offices (name_bn, name_en, phone, email, address_bn, address_en, latitude, longitude, opening_hours_bn, opening_hours_en, division_id, district_id, upazila_id)
            VALUES (:name_bn, :name_en, :phone, :email, :addr_bn, :addr_en, :lat, :lng, :hours_bn, :hours_en, :div_id, :dist_id, :upz_id)
        ");
        $stmt->execute([
            ':name_bn'  => $nameBn,
            ':name_en'  => $nameEn,
            ':phone'    => $phone,
            ':email'    => $email,
            ':addr_bn'   => $addressBn,
            ':addr_en'   => $addressEn,
            ':lat'      => $lat,
            ':lng'      => $lng,
            ':hours_bn' => $hoursBn,
            ':hours_en' => $hoursEn,
            ':div_id'   => $divId,
            ':dist_id'  => $distId,
            ':upz_id'   => $upzId
        ]);

        $id = (int)$db->lastInsertId();
        return [
            'id'       => $id,
            'name_bn'  => $nameBn,
            'name_en'  => $nameEn,
            'phone'    => $phone,
            'email'    => $email,
            'address_bn' => $addressBn,
            'address_en' => $addressEn
        ];
    }
}
