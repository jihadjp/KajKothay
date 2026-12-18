# KajKothay Changelog

## [Phase 6] - 2026-12-19

### Added
- Connected Kotlin Multiplatform shared library (`shared/`) to live PHP 8.2 backend REST APIs (`/api/v1/categories`, `/api/v1/services`, `/api/v1/services/detail`, `/api/v1/offices`, `/api/v1/locations/*`).
- `LocalDataStorage.kt` providing offline-first persistent caching of verified service categories, service details, and government office directory data.
- Interactive Document Checklist screen (`DocumentChecklistScreen.kt`) with local progress persistence across app restarts.
- Citizen Journey Tracking (`JourneyViewModel.kt` & `MyJourneysScreen.kt`) supporting citizen-managed preparation progress (`NOT_STARTED`, `PREPARING_DOCUMENTS`, `READY_TO_APPLY`, `APPLICATION_SUBMITTED`, `COMPLETED`, `CANCELLED`).
- Prominent citizen disclaimers clarifying that journey tracking and checklist progress are citizen-managed and do not constitute an official government application submission.
- Persistent Service Bookmarking (`BookmarkViewModel.kt` & `BookmarksScreen.kt`).
- Live StateFlow integration across `HomeScreen`, `SearchScreen`, `CategoriesScreen`, `ServiceDetailsScreen`, `OfficeFinderScreen`, `OfficeDetailsScreen`, `MyJourneysScreen`, and `BookmarksScreen`.

## [Phase 5] - 2026-12-19

### Added
- Complete React + TypeScript + Vite + Tailwind CSS Admin Dashboard (`admin/src`).
- Admin REST APIs in PHP 8.2 (`/api/v1/admin/dashboard/stats`, `/api/v1/admin/categories`, `/api/v1/admin/offices`).
- Auth integration with `AuthContext.tsx` supporting admin login, token persistence, and logout.
- Live `DashboardPage.tsx` driven by real backend API statistics and review deadline tracking.
- `ServiceListPage.tsx` & `ServiceFormPage.tsx` for creating/editing service records, requirements, documents, fees, and steps.
- `VerificationQueuePage.tsx` for reviewing pending submissions with side-by-side verification preview, mandatory rejection reasons, and backend separation of duties enforcement (`created_by != reviewer_id`).
- `OfficeManagementPage.tsx` managing government office locations, contacts, and opening hours.
- `ContentQualityPage.tsx` for auditing missing sources, expired review dates, and incomplete translations.

## [Phase 4] - 2026-12-18

### Added
- Complete Government Service Management System in PHP 8.2 backend (`backend-php/src/Services/`).
- Service Verification Workflow supporting `DRAFT`, `PENDING_REVIEW`, `VERIFIED`, `NEEDS_UPDATE`, `REJECTED`, and `ARCHIVED` status transitions.
- Separation of duties enforcement blocking editors from self-approving content.
- Database tables for `service_documents`, `service_fees`, `service_versions`, and `service_reviews`.
- Government Office Directory with Divisions, Districts, Upazilas, office contacts, latitude/longitude, opening hours, and supported service mapping.
- KMP Shared Repositories `ServiceRepository` and `OfficeRepository` with automatic offline fallback to `SampleData`.
- Comprehensive `API_DOCUMENTATION.md` and `DATABASE_SCHEMA.md`.

## [Phase 3] - 2026-12-18

### Added
- Migration of production backend to PHP 8.2 + MySQL (cPanel shared hosting ready).
- JWT Authentication & Refresh Token Rotation with token family reuse revocation.
- SHA-256 OTP hashing with 60-second cooldown and 5-attempt limits.
- KMP Platform `SecureTokenStorage` (Android Keystore `EncryptedSharedPreferences` & iOS Keychain).
- PHP Production Audit Test Suite (`AuditTestSuite.php`).

## [Phase 2] - 2026-12-18

### Added
- Material 3 Design System (Teal palette, Light/Dark mode themes, reusable UI components).
- Jetpack Navigation for Compose Multiplatform (`navigation-compose:2.10.0`).
- 18 UI Screens scaffolded with `@Preview` support for Light/Dark modes.

## [Phase 1] - 2026-12-18

### Added
- Monorepo foundation (`androidApp`, `iosApp`, `shared`, `backend`, `admin`).
- Initial setup documentation (`ARCHITECTURE.md`, `SETUP.md`).
