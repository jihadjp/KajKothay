# KajKothay Architecture

KajKothay follows a monorepo structure comprising mobile applications (Android/iOS), a permanent PHP 8.2 + MySQL backend REST API, and a React + TypeScript administrative dashboard.

## 1. Monorepo Structure

- `/androidApp`: Android application layer using Jetpack Compose. Depends on `:shared`.
- `/iosApp`: iOS application layer (Xcode project). Depends on `:shared`.
- `/shared`: Kotlin Multiplatform core containing UI design system, Ktor client, KMP repositories, and Compose screens.
- `/backend-php`: Production PHP 8.2 + MySQL REST API designed for shared cPanel hosting.
- `/admin`: React + TypeScript + Vite administrative dashboard.

## 2. Technology Stack

- **Mobile Shared Code & UI:** Kotlin Multiplatform, Compose Multiplatform, Material 3, Ktor Client.
- **Permanent Backend:** PHP 8.2+, PDO Prepared Statements, MySQL 8.0 / MariaDB, Apache (`.htaccess` front controller).
- **Admin Frontend:** React, TypeScript, Vite, Tailwind CSS.

## 3. Security & Verification Workflow

- **Password Hashing:** BCrypt (`password_hash`).
- **Authentication:** Native HMAC-SHA256 JWT access tokens & family-tracked refresh tokens.
- **OTP Verification:** SHA-256 OTP code hashing, 60s cooldown, 5-attempt verification limit.
- **Service Verification Workflow:** Statuses (`DRAFT`, `PENDING_REVIEW`, `VERIFIED`, `NEEDS_UPDATE`, `REJECTED`, `ARCHIVED`).
- **Separation of Duties:** Content editors cannot approve their own submissions (`created_by != reviewer_id`).
