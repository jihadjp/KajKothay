<?php

namespace KajKothay\AI;

use KajKothay\Common\Response;

class AIHandler {
    private SearchService $searchService;
    private AIService $aiService;

    public function __construct() {
        $this->searchService = new SearchService();
        $this->aiService = new AIService();
    }

    public function search(array $body, ?array $user): void {
        $query = $_GET['q'] ?? $_GET['search'] ?? '';
        $categoryId = isset($_GET['category_id']) ? (int)$_GET['category_id'] : null;

        if (empty(trim($query))) {
            Response::error("Search query 'q' cannot be empty", 400);
        }

        try {
            $results = $this->searchService->search($query, $categoryId);
            Response::success($results);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }

    public function chat(array $body, ?array $user): void {
        $message = trim($body['message'] ?? '');

        if (empty($message)) {
            Response::error("Field 'message' is required", 400);
        }

        try {
            $reply = $this->aiService->processChat($message);
            Response::success($reply);
        } catch (\Exception $e) {
            Response::error($e->getMessage(), 500);
        }
    }
}
