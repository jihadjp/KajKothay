# KajKothay MySQL Database Schema Documentation (Phase 4)

Total Tables: **21**

## Core Tables

1. **`roles`**: System roles (`ROLE_USER`, `ROLE_ADMIN`, `CONTENT_EDITOR`, `CONTENT_REVIEWER`).
2. **`users`**: Registered citizen and admin accounts with BCrypt password hashes.
3. **`user_roles`**: Many-to-many junction linking users to roles.
4. **`refresh_tokens`**: Hashed refresh tokens (`token_hash`) with `family_id` for security rotation & reuse detection.
5. **`otp_tokens`**: SHA-256 hashed OTP codes with `attempts` counter (max 5 attempts).
6. **`service_categories`**: Top-level service classification.
7. **`services`**: Core service master records with status (`DRAFT`, `PENDING_REVIEW`, `VERIFIED`, `NEEDS_UPDATE`, `REJECTED`, `ARCHIVED`), responsible authority, and official application URL.
8. **`service_translations`**: Internationalization titles & descriptions.
9. **`service_requirements`**: Service eligibility rules.
10. **`service_documents`**: Required document checklist entries.
11. **`service_fees`**: Official government fee details and currencies.
12. **`service_steps`**: Sequential application steps.
13. **`service_sources`**: Official source URLs and flags.
14. **`service_versions`**: Audit history payload snapshots of service changes.
15. **`service_reviews`**: Verification audit trail tracking reviewer decisions, comments, and status transitions.
16. **`administrative_divisions`**: 8 Divisions of Bangladesh.
17. **`districts`**: Districts of Bangladesh mapped to divisions.
18. **`upazilas`**: Upazilas mapped to districts.
19. **`offices`**: Government office directory entries with phone, email, address, latitude, longitude, and opening hours.
20. **`office_services`**: Junction linking offices to supported services.
21. **`audit_logs`**: System audit logging table.
