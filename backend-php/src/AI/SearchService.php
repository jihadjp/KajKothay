<?php

namespace KajKothay\AI;

class SearchService {
    private ServiceRetrievalService $retrievalService;

    private array $synonymMap = [
        'jonmo'      => 'জন্ম',
        'nibondhon' => 'নিবন্ধন',
        'passport'  => 'পাসপোর্ট',
        'passpor'   => 'পাসপোর্ট',
        'nid'       => 'জাতীয় পরিচয়পত্র',
        'identity'  => 'জাতীয় পরিচয়পত্র',
        'land'      => 'ভূমি',
        'property'  => 'সম্পত্তি',
        'khotian'   => 'খতিয়ান',
        'namjari'   => 'নামজারি'
    ];

    public function __construct() {
        $this->retrievalService = new ServiceRetrievalService();
    }

    public function search(string $query, ?int $categoryId = null): array {
        $normalized = strtolower(trim($query));
        $translatedQuery = $normalized;

        // Apply synonym mapping for Banglish/transliterated terms
        foreach ($this->synonymMap as $englishTerm => $banglaTerm) {
            if (str_contains($normalized, $englishTerm)) {
                $translatedQuery .= " " . $banglaTerm;
            }
        }

        $results = $this->retrievalService->retrieveVerifiedServices($normalized, 10);

        // If no direct results on exact query, search with normalized translated terms
        if (empty($results) && $translatedQuery !== $normalized) {
            $results = $this->retrievalService->retrieveVerifiedServices(trim($translatedQuery), 10);
        }

        // Suggestions
        $suggestions = [
            "পাসপোর্ট আবেদন প্রক্রিয়া (Passport Application)",
            "জন্ম নিবন্ধন সংশোধন (Birth Certificate Correction)",
            "এনআইডি কার্ড রি-ইস্যু (NID Re-issue)",
            "ই-নামজারি ও খাজনা (e-Mutation & Land Tax)"
        ];

        return [
            'query'        => $query,
            'resultsCount' => count($results),
            'services'     => $results,
            'suggestions'  => $suggestions
        ];
    }
}
