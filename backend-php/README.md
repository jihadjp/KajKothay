# KajKothay PHP 8.2 REST API

Production-ready, lightweight PHP 8.2 + MySQL REST API designed for shared cPanel hosting.

## Architecture

- **PHP Version:** 8.2+
- **Database:** MySQL 8.0+ / MariaDB
- **Routing:** Centralized Front Controller (`public/index.php` & Apache `.htaccess`)
- **Authentication:** Native JWT Access Tokens (24h) & Refresh Tokens (7d)
- **Database Access:** PDO Singleton with Prepared Statements (`KajKothay\Common\Database`)

## API Base Endpoint

`/api/v1`

### Endpoints Implemented

- `POST /api/v1/auth/register` — Register new user
- `POST /api/v1/auth/login` — User authentication & JWT issuance
- `POST /api/v1/auth/refresh` — Refresh access token
- `POST /api/v1/auth/logout` — Revoke refresh tokens
- `POST /api/v1/auth/otp/request` — Request phone verification OTP
- `POST /api/v1/auth/otp/verify` — Verify OTP code
- `GET /api/v1/users/me` — Retrieve current user profile
- `PUT /api/v1/users/me` — Update current user profile

## Local Development Server

```bash
php -S 127.0.0.1:8000 -t public
```
