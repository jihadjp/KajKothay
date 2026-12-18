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

    public function getServices(string $search = '', ?int $categoryId = null, ?string $status = 'VERIFIED'): array {
        $db = $this->getDb();
        $sql = "SELECT s.id, s.category_id, s.code, s.title_bn, s.title_en, s.description_bn, s.description_en,
                       s.responsible_authority, s.official_url, s.processing_time_bn, s.processing_time_en,
                       s.status, s.last_verified_at, sc.name_bn as category_bn, sc.name_en as category_en
                FROM services s
                LEFT JOIN service_categories sc ON s.category_id = sc.id
                WHERE 1=1";
        $params = [];

        if (!empty($status)) {
            $sql .= " AND s.status = :status";
            $params[':status'] = $status;
        }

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
        $stmt = $db->prepare(
            "SELECT s.*, sc.name_bn as category_bn, sc.name_en as category_en
             FROM services s
             LEFT JOIN service_categories sc ON s.category_id = sc.id
             WHERE s.id = :id"
        );
        $stmt->execute([':id' => $id]);
        $service = $stmt->fetch();

        if (!$service) {
            return null;
        }

        // Fetch requirements
        $reqStmt = $db->prepare("SELECT id, title_bn, title_en, is_mandatory, order_num FROM service_requirements WHERE service_id = :id ORDER BY order_num ASC");
        $reqStmt->execute([':id' => $id]);
        $service['requirements'] = $reqStmt->fetchAll() ?: [];

        // Fetch documents
        $docStmt = $db->prepare("SELECT id, title_bn, title_en, is_mandatory FROM service_documents WHERE service_id = :id ORDER BY id ASC");
        $docStmt->execute([':id' => $id]);
        $service['documents'] = $docStmt->fetchAll() ?: [];

        // Fetch fees
        $feeStmt = $db->prepare("SELECT id, fee_amount, currency, fee_details_bn, fee_details_en FROM service_fees WHERE service_id = :id");
        $feeStmt->execute([':id' => $id]);
        $service['fees'] = $feeStmt->fetchAll() ?: [];

        // Fetch steps
        $stepStmt = $db->prepare("SELECT id, step_number, title_bn, title_en, description_bn, description_en FROM service_steps WHERE service_id = :id ORDER BY step_number ASC");
        $stepStmt->execute([':id' => $id]);
        $service['steps'] = $stepStmt->fetchAll() ?: [];

        // Fetch sources
        $srcStmt = $db->prepare("SELECT id, name, url, official_flag FROM service_sources WHERE service_id = :id");
        $srcStmt->execute([':id' => $id]);
        $service['sources'] = $srcStmt->fetchAll() ?: [];

        // Fetch verification review history
        $reviewStmt = $db->prepare("
            SELECT r.id, r.previous_status, r.new_status, r.comments, r.created_at, u.full_name as reviewer_name
            FROM service_reviews r
            JOIN users u ON r.reviewer_id = u.id
            WHERE r.service_id = :id
            ORDER BY r.created_at DESC
        ");
        $reviewStmt->execute([':id' => $id]);
        $service['reviews'] = $reviewStmt->fetchAll() ?: [];

        return $service;
    }

    public function createService(array $data, int $userId): array {
        $db = $this->getDb();
        $db->beginTransaction();

        try {
            $code = $data['code'] ?? ('srv_' . uniqid());
            $titleBn = $data['titleBn'] ?? '';
            $titleEn = $data['titleEn'] ?? '';
            $descBn = $data['descriptionBn'] ?? null;
            $descEn = $data['descriptionEn'] ?? null;
            $categoryId = isset($data['categoryId']) ? (int)$data['categoryId'] : null;
            $authority = $data['responsibleAuthority'] ?? null;
            $officialUrl = $data['officialUrl'] ?? null;
            $procTimeBn = $data['processingTimeBn'] ?? null;
            $procTimeEn = $data['processingTimeEn'] ?? null;

            // Rule: Newly created services MUST NOT automatically become VERIFIED (defaults to DRAFT or PENDING_REVIEW)
            $status = in_array(($data['status'] ?? ''), ['DRAFT', 'PENDING_REVIEW']) ? $data['status'] : 'DRAFT';

            $stmt = $db->prepare("
                INSERT INTO services (category_id, code, title_bn, title_en, description_bn, description_en,
                                     responsible_authority, official_url, processing_time_bn, processing_time_en,
                                     status, created_by)
                VALUES (:cat_id, :code, :title_bn, :title_en, :desc_bn, :desc_en,
                        :authority, :official_url, :proc_bn, :proc_en,
                        :status, :created_by)
            ");
            $stmt->execute([
                ':cat_id'       => $categoryId,
                ':code'         => $code,
                ':title_bn'     => $titleBn,
                ':title_en'     => $titleEn,
                ':desc_bn'      => $descBn,
                ':desc_en'      => $descEn,
                ':authority'    => $authority,
                ':official_url' => $officialUrl,
                ':proc_bn'      => $procTimeBn,
                ':proc_en'      => $procTimeEn,
                ':status'       => $status,
                ':created_by'   => $userId
            ]);

            $serviceId = (int)$db->lastInsertId();

            // Record initial version in service_versions
            $versionStmt = $db->prepare("INSERT INTO service_versions (service_id, version_number, payload_json, created_by) VALUES (:srv_id, 1, :payload, :user_id)");
            $versionStmt->execute([
                ':srv_id'  => $serviceId,
                ':payload' => json_encode($data, JSON_UNESCAPED_UNICODE),
                ':user_id' => $userId
            ]);

            $db->commit();
            return $this->getServiceById($serviceId);
        } catch (\Exception $e) {
            if ($db->inTransaction()) {
                $db->rollBack();
            }
            throw $e;
        }
    }

    public function verifyService(int $serviceId, int $reviewerUserId, string $newStatus, ?string $comments = null): array {
        $db = $this->getDb();
        $db->beginTransaction();

        try {
            $allowedStatuses = ['DRAFT', 'PENDING_REVIEW', 'VERIFIED', 'NEEDS_UPDATE', 'REJECTED', 'ARCHIVED'];
            if (!in_array($newStatus, $allowedStatuses)) {
                throw new \Exception("Invalid verification status: $newStatus");
            }

            $stmt = $db->prepare("SELECT * FROM services WHERE id = :id FOR UPDATE");
            $stmt->execute([':id' => $serviceId]);
            $service = $stmt->fetch();

            if (!$service) {
                throw new \Exception("Service not found");
            }

            // Rule: Editors CANNOT approve their own content when separation of duties is enabled
            if ($newStatus === 'VERIFIED' && (int)$service['created_by'] === $reviewerUserId) {
                throw new \Exception("Separation of duties violation: Editors cannot approve their own content.");
            }

            $prevStatus = $service['status'];

            // Update status
            $lastVerifiedAt = ($newStatus === 'VERIFIED') ? date('Y-m-d H:i:s') : $service['last_verified_at'];
            $nextReviewAt = ($newStatus === 'VERIFIED') ? date('Y-m-d H:i:s', strtotime('+6 months')) : $service['next_review_at'];

            $updateStmt = $db->prepare("
                UPDATE services
                SET status = :status, last_verified_at = :verified_at, next_review_at = :review_at
                WHERE id = :id
            ");
            $updateStmt->execute([
                ':status'      => $newStatus,
                ':verified_at' => $lastVerifiedAt,
                ':review_at'   => $nextReviewAt,
                ':id'          => $serviceId
            ]);

            // Record verification audit in service_reviews
            $reviewStmt = $db->prepare("
                INSERT INTO service_reviews (service_id, reviewer_id, previous_status, new_status, comments)
                VALUES (:service_id, :reviewer_id, :prev_status, :new_status, :comments)
            ");
            $reviewStmt->execute([
                ':service_id'  => $serviceId,
                ':reviewer_id' => $reviewerUserId,
                ':prev_status' => $prevStatus,
                ':new_status'  => $newStatus,
                ':comments'    => $comments
            ]);

            $db->commit();
            return $this->getServiceById($serviceId);
        } catch (\Exception $e) {
            if ($db->inTransaction()) {
                $db->rollBack();
            }
            throw $e;
        }
    }
}
