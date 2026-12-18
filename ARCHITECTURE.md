# KajKothay Architecture

KajKothay follows a monorepo structure encompassing mobile applications, a backend service, and an administrative web interface.

## 1. Monorepo Structure

- `/androidApp`: The Android specific application layer. Depends on `:shared`.
- `/iosApp`: The iOS specific application layer (Xcode project). Depends on `:shared`.
- `/shared`: The Kotlin Multiplatform core. Contains shared business logic, view models, and the Compose Multiplatform UI components, including the Design System.
- `/backend`: The Spring Boot API backend. Provides data and services to the mobile apps and admin panel.
- `/admin`: The React + TypeScript administrative web dashboard.

## 2. Technology Stack

- **Mobile Shared Code & UI:** Kotlin Multiplatform, Compose Multiplatform
- **Android Target:** Kotlin, Jetpack Compose
- **iOS Target:** Kotlin (via KMP), Swift
- **Backend:** Spring Boot (Kotlin), Java 21
- **Admin Frontend:** React, TypeScript, Vite
- **Build System:** Gradle (Kotlin DSL) for mobile and backend, npm/yarn for Admin.

## 3. Design System (`:shared/theme`)

The application's core visual identity is centrally managed in the `:shared` module using Material 3 principles:
- **Primary Color:** KajKothayTeal (`#008479`)
- **Secondary Color:** KajKothayGreen (`#2E8A5E`)
- **Typography:** Configured to support both English and Bengali content.
