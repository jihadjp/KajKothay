# KajKothay Setup Guide

This guide covers running the various components of the KajKothay monorepo.

## Prerequisites

- Java Development Kit (JDK) 21
- Android Studio Ladybug or newer
- Node.js (v24+) and npm
- Docker (optional, for backend databases later)
- Xcode (macOS only, for iOS builds)

## 1. Running the Mobile Apps (Android & iOS)

The mobile apps share code via Kotlin Multiplatform.

### Android

1. Open the project in Android Studio.
2. Select the `androidApp` run configuration from the toolbar.
3. Select an emulator or connected device.
4. Click **Run**.
5. Alternatively, via CLI: `./gradlew :androidApp:installDebug`

### iOS (macOS only)

1. You can run the `iosApp` run configuration directly from Android Studio (requires the Kotlin Multiplatform plugin).
2. Or, open `iosApp/iosApp.xcodeproj` in Xcode and run it on a simulator or device.

## 2. Running the Spring Boot Backend

The backend provides the API for the application.

1. Open a terminal at the project root.
2. Run the bootrun task:
   ```bash
   ./gradlew :backend:bootRun
   ```
3. The server will start, typically on `http://localhost:8080`.
4. You can verify it by visiting `http://localhost:8080/` which should return a welcome message.

## 3. Running the React Admin Panel

The admin panel is built with React and Vite.

1. Open a terminal and navigate to the `admin` directory:
   ```bash
   cd admin
   ```
2. Install dependencies (if not already done):
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm run dev
   ```
4. The admin panel will start, typically on `http://localhost:5173`.
