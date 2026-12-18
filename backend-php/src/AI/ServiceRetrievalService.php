<?php

namespace KajKothay\AI;

use KajKothay\Common\Database;
use PDO;

class ServiceRetrievalService {
    private function getDb(): PDO {
        return Database::getConnection();
    }

    /**
     * Retrieve ONLY publicly approved VERIFIED services for AI grounding
     */
    public function retrieveVerifiedServices(string $query, int $limit = 5): array {
        $db = $this->getDb();
        $searchTerm = "%$query%";

        $sql = "
            SELECT s.id, s.code, s.title_bn, s.title_en, s.description_bn, s.description_en,
                   s.responsible_authority, s.official_url, s.processing_time_bn, s.processing_time_en,
                   s.status, s.last_verified_at, sc.name_bn as category_bn, sc.name_en as category_en
            FROM services s
            LEFT JOIN service_categories sc ON s.category_id = sc.id
            WHERE s.status = 'VERIFIED'
              AND (
                  s.title_bn LIKE :search
               OR s.title_en LIKE :search
               OR s.description_bn LIKE :search
               OR s.description_en LIKE :search
               OR s.code LIKE :search
               OR sc.name_bn LIKE :search
               OR sc.name_en LIKE :search
              )
            ORDER BY s.id ASC
            LIMIT :limit
        ";

        $stmt = $db->prepare($sql);
        $stmt->bindValue(':search', $searchTerm, PDO::PARAM_STR);
        $stmt->bindValue(':limit', $limit, PDO::PARAM_INT);
        $stmt->execute();

        $services = $stmt->fetchAll() ?: [];

        // Enrich each service with requirements, documents, and fees
        foreach ($services as &$srv) {
            $id = $srv['id'];

            // Requirements
            $reqStmt = $db->prepare("SELECT title_bn, title_en FROM service_requirements WHERE service_id = :id ORDER BY order_num ASC");
            $reqStmt->execute([':id' => $id]);
            $srv['requirements'] = $reqStmt->fetchAll() ?: [];

            // Documents
            $docStmt = $db->prepare("SELECT title_bn, title_en FROM service_documents WHERE service_id = :id");
            $docStmt->execute([':id' => $id]);
            $srv['documents'] = $docStmt->fetchAll() ?: [];

            // Fees
            $feeStmt = $db->prepare("SELECT fee_amount, currency, fee_details_bn, fee_details_en FROM service_fees WHERE service_id = :id");
            $feeStmt->execute([':id' => $id]);
            $srv['fees'] = $feeStmt->fetchAll() ?: [];
        }

        return $services;
    }
}
