# KajKothay Security Audit Report & Policy

**Audit Date:** December 19, 2026  
**Audited Subsystems:** PHP 8.2 Backend, KMP Mobile Library (`shared/`), React Admin Dashboard (`admin/`)  
**Overall Security Rating:** HIGH (Production Hardened)

---

## 1. Authentication & Key Management

- **Password Hashing:** Enforces `PASSWORD_BCRYPT` with salt auto-generation in `AuthService.php`.
- **JWT Access Tokens:** Signed using HMAC-SHA256 with a 64-character secret (`JWT_SECRET`). 24-hour expiration (`JWT_EXPIRATION=86400`).
- **Refresh Token Rotation & Reuse Detection:**
  - Tokens are stored strictly as SHA-256 hashes (`token_hash`) in `refresh_tokens`.
  - **Expired tokens**: Return HTTP 401 without affecting other active sessions.
  - **Reused revoked tokens (`revoked = 1`)**: Immediately revokes all tokens within that session's `family_id` to prevent stolen token attacks.
  - **Race Condition Prevention**: Enforces PDO transactions with `SELECT ... FOR UPDATE` row-level locks.
- **HMAC-SHA256 OTP Code Protection:**
  - OTP codes are hashed using `hash_hmac('sha256', $code, $otpSecret)` using a server-side `OTP_SECRET_KEY` env secret to protect against rainbow table attacks if database records are compromised.
  - Verifies using constant-time `hash_equals()`.
  - Enforces 60-second resend cooldown and 5-attempt failed verification limit.
- **Mobile Secure Token Storage:**
  - `SecureTokenStorage` (Android Keystore `EncryptedSharedPreferences` & iOS Keychain) stores only sensitive JWT tokens.
  - Non-sensitive application data uses `AppPreferencesStorage`.

---

## 2. Authorization & Separation of Duties

- **Backend RBAC Enforcement:** Role-based access control evaluated on the PHP backend (`ROLE_USER`, `ROLE_ADMIN`, `CONTENT_EDITOR`, `CONTENT_REVIEWER`).
- **Separation of Duties:** Enforced in `ServiceService::verifyService()` (`created_by != reviewer_id` required for status approval to `VERIFIED`). Editors cannot self-approve their own submissions.

---

## 3. Web & Network Security

- **Environment File Access Denial (`.htaccess`)**: Web access to `.env`, `.env.example`, `.git`, and SQL scripts is denied with HTTP 403.
- **Security Headers**: Enforces `X-Content-Type-Options: nosniff`, `X-Frame-Options: SAMEORIGIN`, `X-XSS-Protection: 1; mode=block`.
- **CORS Allowlist**: Configured headers in `public/index.php`.
- **Input Validation**: Enforces phone format regex (`/^[0-9+]{10,15}$/`), `filter_var(FILTER_VALIDATE_EMAIL)`, and string length bounds.
- **SQL Injection Prevention**: 100% of database queries use PDO prepared statements with bound parameters.

---

## 4. AI Grounding & Privacy

- **Data Privacy**: No passwords, OTPs, or JWT tokens are sent to AI providers or logged.
- **Strict Grounding**: The AI engine queries only publicly approved `VERIFIED` services and presents clear disclaimers that KajKothay is an independent citizen helper platform.
