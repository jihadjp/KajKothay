# KajKothay — cPanel Shared Hosting Deployment Guide (PHP 8.2 + MySQL)

This guide details deploying the KajKothay production PHP 8.2 REST API onto shared cPanel hosting.

---

## 1. Environment & Prerequisites

- **PHP Version:** PHP 8.2+ (Enable `pdo_mysql`, `mbstring`, `json`, `openssl`, `curl` extensions in cPanel -> *Select PHP Version*).
- **Database:** MySQL 8.0+ or MariaDB 10.4+.
- **Web Server:** Apache with `mod_rewrite` and `mod_headers` enabled.

---

## 2. Step-by-Step Deployment

### Step 1: Create MySQL Database & User in cPanel
1. Log into your **cPanel**.
2. Open **MySQL® Database Wizard**.
3. Create database: `youruser_kajkothay`.
4. Create user: `youruser_dbuser` and set a secure password.
5. Grant **ALL PRIVILEGES** to `youruser_dbuser` on `youruser_kajkothay`.

### Step 2: Import Database Schema & Seeders
1. In cPanel, open **phpMyAdmin**.
2. Select database `youruser_kajkothay`.
3. Click **Import** and upload `backend-php/database/schema.sql`.
4. Click **Import** and upload `backend-php/database/seeders.sql`.

### Step 3: Upload Application Files (Outside Web Root for Security)
For optimal security on cPanel, keep all PHP classes and configurations outside `public_html`:

1. Upload the entire `backend-php/` directory to `/home/youruser/kajkothay-backend/`.
2. Move only the contents of `backend-php/public/` (`index.php`, `.htaccess`) into your web document root (e.g. `/home/youruser/public_html/api/` or `/home/youruser/public_html/`).

### Step 4: Configure Environment File (`.env`)
Create `/home/youruser/kajkothay-backend/.env` with the following variables:

```ini
APP_ENV=production
APP_DEBUG=false
APP_URL=https://api.yourdomain.com

DB_HOST=127.0.0.1
DB_PORT=3306
DB_DATABASE=youruser_kajkothay
DB_USERNAME=youruser_dbuser
DB_PASSWORD=YOUR_SECURE_MYSQL_PASSWORD

JWT_SECRET=YOUR_64_CHARACTER_RANDOM_SECRET_KEY
JWT_ACCESS_EXPIRATION=86400
JWT_REFRESH_EXPIRATION=604800

OTP_EXPIRATION_MINUTES=5
```

### Step 5: Adjust `public_html/index.php` Paths
In `public_html/api/index.php`, update the require paths if `backend-php` resides outside `public_html`:

```php
require_once '/home/youruser/kajkothay-backend/src/Common/Response.php';
require_once '/home/youruser/kajkothay-backend/src/Common/Database.php';
require_once '/home/youruser/kajkothay-backend/src/Common/Router.php';
require_once '/home/youruser/kajkothay-backend/src/Security/JwtHandler.php';
require_once '/home/youruser/kajkothay-backend/src/Users/UserService.php';
require_once '/home/youruser/kajkothay-backend/src/Users/UserHandler.php';
require_once '/home/youruser/kajkothay-backend/src/Auth/OtpService.php';
require_once '/home/youruser/kajkothay-backend/src/Auth/AuthService.php';
require_once '/home/youruser/kajkothay-backend/src/Auth/AuthHandler.php';
```

---

## 3. Verify Deployment

Run a cURL request to verify the deployed API:

```bash
curl -X GET https://api.yourdomain.com/
```

Expected JSON response:
```json
{
  "success": true,
  "message": "Welcome to KajKothay Backend API",
  "data": {
    "service": "KajKothay PHP 8.2 REST API",
    "version": "1.0.0"
  },
  "timestamp": "2026-12-18T18:00:00+00:00"
}
```
