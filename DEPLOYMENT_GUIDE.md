# KajKothay Production Deployment Guide

This guide details the step-by-step production deployment procedures for cPanel Shared Hosting, React Admin Panel, and Android Application Release.

---

## 1. PHP 8.2 Backend Deployment (cPanel Shared Hosting)

### Prerequisites
- cPanel shared hosting with PHP 8.2+ and PDO MySQL extension enabled.
- MySQL 8.0 or MariaDB database instance.
- Apache web server with `mod_rewrite` enabled.

### Steps
1. **Upload Files**: Upload the contents of `backend-php/` to your cPanel target folder (e.g. `/public_html/api` or a subdomain `api.kajkothay.org`).
2. **Database Setup**:
   - Create a MySQL database and user in cPanel.
   - Import `backend-php/database/schema.sql`.
   - Import `backend-php/database/seeders.sql`.
3. **Environment Configuration**:
   - Copy `backend-php/.env.example` to `backend-php/.env`.
   - Update database credentials, `JWT_SECRET`, `OTP_SECRET_KEY`, and optional `AI_API_KEY`.
4. **Apache Document Root & `.htaccess`**:
   - Ensure Apache document root points to `public/` directory (or verify `public/.htaccess` rewrites requests to `public/index.php`).
   - Verify security rules in `.htaccess` deny public access to `.env` and `.git`.

---

## 2. React Admin Dashboard Deployment

### Steps
1. Open terminal in `admin/` folder.
2. Ensure production API URL is set in `admin/src/api/client.ts` or via `VITE_API_URL`.
3. Build static web distribution:
   ```bash
   npm run build
   ```
4. Upload contents of `admin/dist/` to cPanel static web directory (e.g. `admin.kajkothay.org`).
5. Configure `.htaccess` in admin web directory for Single Page Application (SPA) routing:
   ```apache
   <IfModule mod_rewrite.c>
     RewriteEngine On
     RewriteBase /
     RewriteRule ^index\.html$ - [L]
     RewriteCond %{REQUEST_FILENAME} !-f
     RewriteCond %{REQUEST_FILENAME} !-d
     RewriteRule . /index.html [L]
   </IfModule>
   ```

---

## 3. Android Release Application (AAB / APK)

### Steps
1. Configure production backend URL in `shared/src/commonMain/kotlin/.../network/KtorClient.kt`.
2. Generate signed Android App Bundle (AAB) or Release APK via Gradle:
   ```bash
   ./gradlew :androidApp:bundleRelease
   ```
3. Test release build on physical devices prior to Play Store submission.
