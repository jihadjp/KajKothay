<?php

namespace KajKothay\AI;

class AIService {
    private ServiceRetrievalService $retrievalService;

    public function __construct() {
        $this->retrievalService = new ServiceRetrievalService();
    }

    public function processChat(string $userMessage): array {
        $cleanMessage = trim($userMessage);

        if (empty($cleanMessage)) {
            throw new \Exception("Message cannot be empty");
        }

        // 1. Retrieve publicly approved VERIFIED services
        $retrievedServices = $this->retrievalService->retrieveVerifiedServices($cleanMessage, 3);

        // 2. Build Grounded Prompt
        $prompt = PromptBuilder::buildGroundedPrompt($cleanMessage, $retrievedServices);

        $apiKey = $_ENV['AI_API_KEY'] ?? null;
        $answer = "";
        $isLiveAi = false;

        if (!empty($apiKey)) {
            // Live AI API Call (if provider credentials configured)
            $answer = $this->callLiveAiProvider($apiKey, $prompt);
            $isLiveAi = true;
        }

        // Fallback to Grounded Database Retrieval Engine response
        if (empty($answer)) {
            $answer = $this->generateGroundedFallbackResponse($cleanMessage, $retrievedServices);
        }

        $relevantServices = array_map(function($srv) {
            return [
                'id'                   => $srv['id'],
                'code'                 => $srv['code'],
                'title_bn'             => $srv['title_bn'],
                'title_en'             => $srv['title_en'],
                'responsible_authority' => $srv['responsible_authority'],
                'official_url'         => $srv['official_url'],
                'last_verified_at'     => $srv['last_verified_at']
            ];
        }, $retrievedServices);

        $followUps = [
            "প্রয়োজনীয় কাগজপত্র দেখতে চাই (View Required Documents)",
            "নিকটস্থ অফিস কোথায়? (Where is the nearest office?)",
            "সরকারী ফি কত? (What is the official fee?)"
        ];

        return [
            'answer'           => $answer,
            'isLiveAi'         => $isLiveAi,
            'grounded'         => true,
            'relevantServices' => $relevantServices,
            'followUps'        => $followUps,
            'disclaimer'       => 'KajKothay একটি স্বাধীন নাগরিক সহায়তামূলক প্ল্যাটফর্ম। সকল তথ্য ডেটাবেসে সংরক্ষিত যাচাইকৃত সরকারী উৎস থেকে সংগৃহীত।'
        ];
    }

    private function generateGroundedFallbackResponse(string $query, array $services): string {
        if (empty($services)) {
            return "মাফ করবেন, আমাদের ডেটাবেসে \"$query\" এর জন্য কোনো সরাসরি যাচাইকৃত সরকারী সেবা পাওয়া যায়নি। আপনি বিভাগ নির্বাচন করে অথবা অনুসন্ধান বারে সুনির্দিষ্ট শব্দ ব্যবহার করে পুনরায় চেষ্টা করতে পারেন।";
        }

        $first = $services[0];
        $response = "আপনার জিজ্ঞাসিত \"{$first['title_bn']} ({$first['title_en']})\" সেবার জন্য আমাদের ডেটাবেসে যাচাইকৃত তথ্য পাওয়া গেছে:\n\n";
        $response .= "• দায়িত্বপ্রাপ্ত কর্তৃপক্ষ: " . ($first['responsible_authority'] ?: 'সরকারী বিভাগ') . "\n";

        if (!empty($first['processing_time_bn'])) {
            $response .= "• আনুমানিক সময়: " . $first['processing_time_bn'] . " (" . $first['processing_time_en'] . ")\n";
        }

        if (!empty($first['official_url'])) {
            $response .= "• অফিসিয়াল আবেদন পোর্টাল: " . $first['official_url'] . "\n";
        }

        if (!empty($first['documents'])) {
            $docs = array_map(fn($d) => $d['title_bn'], $first['documents']);
            $response .= "• প্রয়োজনীয় কাগজপত্র: " . implode(", ", $docs) . "\n";
        }

        $response .= "\nবিজ্ঞপ্তি: KajKothay কোনো সরকারী সেবা প্রদানকারী কর্তৃপক্ষ নয়। সকল সেবা আবেদন অফিসিয়াল পোর্টালে সম্পন্ন করুন।";
        return $response;
    }

    private function callLiveAiProvider(string $apiKey, string $prompt): string {
        // Reserved for live AI API HTTP requests when AI_API_KEY is configured
        return "";
    }
}
