<?php

namespace KajKothay\AI;

class PromptBuilder {
    public static function buildGroundedPrompt(string $userMessage, array $retrievedServices): string {
        $contextText = "RETRIEVED VERIFIED GOVERNMENT SERVICES DATABASE RECORDS:\n";

        if (empty($retrievedServices)) {
            $contextText .= "No matching verified government service records found in database.\n";
        } else {
            foreach ($retrievedServices as $idx => $srv) {
                $num = $idx + 1;
                $contextText .= "[$num] Title: {$srv['title_en']} ({$srv['title_bn']})\n";
                $contextText .= "    Code: {$srv['code']}\n";
                $contextText .= "    Authority: {$srv['responsible_authority']}\n";
                $contextText .= "    Official URL: {$srv['official_url']}\n";
                $contextText .= "    Processing Time: {$srv['processing_time_en']} ({$srv['processing_time_bn']})\n";
                $contextText .= "    Last Verified: {$srv['last_verified_at']}\n";

                if (!empty($srv['documents'])) {
                    $docs = array_map(fn($d) => $d['title_en'] . " (" . $d['title_bn'] . ")", $srv['documents']);
                    $contextText .= "    Documents Required: " . implode(", ", $docs) . "\n";
                }

                if (!empty($srv['fees'])) {
                    $fees = array_map(fn($f) => $f['fee_amount'] . " " . $f['currency'] . " - " . $f['fee_details_en'], $srv['fees']);
                    $contextText .= "    Fees: " . implode("; ", $fees) . "\n";
                }
                $contextText .= "\n";
            }
        }

        $instructions = "
STRICT GROUNDING INSTRUCTIONS FOR KAJKOTHAY AI ASSISTANT:
1. Answer the citizen's question strictly using ONLY the retrieved verified records above.
2. NEVER invent fees, eligibility rules, documents, or government URLs not present in the records.
3. If no matching record is found, state clearly: 'মাফ করবেন, আমাদের ডেটাবেসে আপনার জিজ্ঞাসিত তথ্যটির জন্য কোনো যাচাইকৃত রেকর্ড খুঁজে পাওয়া যায়নি।' ('Sorry, no verified record was found in our database for your query.').
4. ALWAYS cite official URLs and mention that KajKothay is an independent citizen helper platform that does not submit government applications.
5. Answer in the user's preferred language (Bangla / English).
";

        return $contextText . "\n" . $instructions . "\nUSER CITIZEN QUESTION:\n" . $userMessage;
    }
}
