# KajKothay — Bangladesh Citizen Service Navigation System

KajKothay (কাজ কোথায়) is an independent, Bangladesh-wide citizen service navigation platform. It helps citizens discover verified information regarding government services, required document checklists, official fees, processing times, and government office locations.

> **Disclaimer:** KajKothay is an independent citizen helper platform. It is not an official government application, government authority, or government-endorsed service.

---

## 🚀 Key Features & Subsystems

1. **Kotlin Multiplatform Mobile App (`shared/` & `androidApp/`)**:
   - Compose Multiplatform UI with Material 3 Teal design system.
   - Grounded smart search and interactive AI Assistant.
   - Interactive document checklist generator with offline progress persistence.
   - Government office directory with location hierarchy (Divisions, Districts, Upazilas).
   - Citizen application journey tracker (`MyJourneysScreen`).
   - Platform-specific secure token storage (`EncryptedSharedPreferences` on Android, `Keychain` on iOS).

2. **Production PHP 8.2 Backend REST API (`backend-php/`)**:
   - High-performance, modular PHP monolith for cPanel shared hosting.
   - JWT authentication & refresh token family rotation reuse revocation.
   - HMAC-SHA256 OTP security (60s resend cooldown, 5-attempt limit).
   - Service Verification Workflow (`DRAFT`, `PENDING_REVIEW`, `VERIFIED`, `NEEDS_UPDATE`, `REJECTED`, `ARCHIVED`).
   - Grounded AI search engine with Bangla, English, and Banglish transliteration support.

3. **React Admin Dashboard (`admin/`)**:
   - React + TypeScript + Vite + Tailwind CSS dashboard.
   - Real-time overview metrics, review deadline warnings, and audit logs.
   - Verification Queue with side-by-side comparison and separation of duties enforcement (`created_by != reviewer_id`).
   - Office directory management and content quality hygiene monitor.

---

## 📚 Project Documentation

- [API Documentation](API_DOCUMENTATION.md)
- [Database Schema Reference](DATABASE_SCHEMA.md)
- [Architecture Overview](ARCHITECTURE.md)
- [Setup & Installation Guide](SETUP.md)
- [Security Audit Report](SECURITY_AUDIT.md)
- [Testing & Verification Report](TESTING_REPORT.md)
- [Production Deployment Guide](DEPLOYMENT_GUIDE.md)
- [Database Backup & Recovery Guide](BACKUP_RESTORE_GUIDE.md)
- [Production Readiness Checklist](PRODUCTION_READINESS_CHECKLIST.md)
- [Changelog](CHANGELOG.md)

---

## ⚡ Quick Start

### 1. PHP Backend
```bash
cd backend-php
cp .env.example .env
php -S 127.0.0.1:8000 -t public
```

### 2. Android App
Open project in Android Studio and run `:androidApp`.

### 3. Admin Dashboard
```bash
cd admin
npm install
npm run dev
```
