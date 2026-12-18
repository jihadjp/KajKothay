# KajKothay Setup Guide

## Prerequisites

- PHP 8.2+
- MySQL 8.0+ / MariaDB
- Java JDK 21 & Android Studio
- Node.js (v24+) & npm

## 1. Running the PHP 8.2 Backend

1. Import `backend-php/database/schema.sql` into MySQL.
2. Import `backend-php/database/seeders.sql`.
3. Configure `backend-php/.env` credentials.
4. Start local PHP server:
   ```bash
   cd backend-php
   php -S 127.0.0.1:8000 -t public
   ```
5. Test endpoint: `curl http://127.0.0.1:8000/`

## 2. Running the Mobile Application (Android)

1. Open the project in Android Studio.
2. Select `androidApp` configuration and click **Run**.
3. Or via CLI: `./gradlew :androidApp:installDebug`

## 3. Running the React Admin Panel

1. Navigate to `admin` folder:
   ```bash
   cd admin
   npm install
   npm run dev
   ```
2. Open `http://localhost:5173`.
