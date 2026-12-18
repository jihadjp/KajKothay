# KajKothay 🇧🇩

### The Right Service. The Right Place. The Right Way.

**KajKothay** is a citizen-focused service navigation platform designed to make public services in Bangladesh easier to discover, understand, and access.

Our mission is to help citizens find the right government services, understand application procedures, prepare required documents, locate responsible offices, and organize their service journey through one accessible platform.

> **Our Vision:** Making public services in Bangladesh more understandable, accessible, and citizen-friendly.

---

## 🚀 Project Overview

Navigating public services can be confusing. Citizens often struggle to identify the correct service, understand eligibility requirements, prepare documents, find the responsible office, and follow the application process.

KajKothay aims to simplify this experience through a unified digital platform.

### What We Aim to Provide

- 🔎 **Smart Service Discovery** – Find relevant public services easily.
- 📋 **Document Checklist** – Understand and organize required documents.
- 🏢 **Office Directory** – Discover responsible government offices and their contact information.
- 🧭 **Service Journey Tracker** – Organize personal service application progress.
- 🌐 **Multilingual Experience** – Support Bengali and English.
- 🤖 **AI-Powered Assistance** – Help users understand services using reliable, verified information.
- 🔔 **Reminders & Notifications** – Keep track of important service-related tasks.
- 🛠️ **Admin Dashboard** – Manage service information, offices, and content verification.

## 🎯 Project Goals

1. Make public service information easier to understand.
2. Reduce confusion about application procedures.
3. Help citizens prepare the necessary documents.
4. Improve access to information about responsible offices.
5. Build a reliable and scalable citizen service platform.
6. Support digital inclusion across Bangladesh.

---

## 🧰 Technology Stack

### Mobile Application

| Technology | Purpose |
|---|---|
| Kotlin Multiplatform (KMP) | Shared mobile application logic |
| Compose Multiplatform | Cross-platform UI |
| Material 3 | UI design system |
| Kotlin Coroutines & Flow | Asynchronous operations |
| Ktor Client | API communication |
| Kotlinx Serialization | Data serialization |
| SQLDelight | Local database |
| Koin | Dependency injection |
| Coil 3 | Image loading |

### Backend

| Technology | Purpose |
|---|---|
| Kotlin | Backend programming language |
| Spring Boot | REST API framework |
| Java 21 | Runtime and development |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database access |
| PostgreSQL | Relational database |
| Flyway | Database migrations |
| OpenAPI / Swagger | API documentation |

### Admin Dashboard

| Technology | Purpose |
|---|---|
| React | Frontend framework |
| TypeScript | Type-safe development |
| Vite | Development and build tooling |
| Tailwind CSS | UI styling |
| TanStack Query | Server-state management |
| React Hook Form | Form management |
| Zod | Schema validation |

### DevOps & Tools

- Git & GitHub
- Docker & Docker Compose
- GitHub Actions
- Gradle
- Android Studio

---

## 🏗️ Project Architecture

KajKothay follows a monorepo structure to manage the mobile application, backend, and admin dashboard in one repository.

```text
KajKothay/
│
├── androidApp/
│   └── Android application entry point
│
├── shared/
│   └── Kotlin Multiplatform shared module
│       └── src/
│           └── commonMain/
│               └── kotlin/
│                   └── ...
│
├── backend/
│   └── Spring Boot backend
│
├── admin/
│   └── React + TypeScript admin dashboard
│
├── gradle/
│   └── Gradle configuration
│
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── ARCHITECTURE.md
├── SETUP.md
└── README.md
```

*The structure may evolve as development progresses.*

---

## 📱 Mobile Application Screens

The initial mobile UI foundation includes the following screens:

| Screen | Status |
|---|---|
| Splash Screen | UI Implemented |
| Onboarding | UI Implemented |
| Language Selection | UI Implemented |
| Login | UI Implemented |
| OTP Verification | UI Implemented |
| Home | UI Implemented |
| Search | UI Implemented |
| Categories | UI Implemented |
| Service Details | UI Implemented |
| Document Checklist | UI Implemented |
| Office Finder | UI Implemented |
| Office Details | UI Implemented |
| My Journeys | UI Implemented |
| Notifications | UI Implemented |
| Bookmarks | UI Implemented |
| Profile | UI Implemented |
| Settings | UI Implemented |
| Help & Support | UI Implemented |

**Note:** UI implementation does not mean all screens are connected to production APIs or fully functional.

---

## 📊 Development Progress

| Phase | Description | Status |
|---|---|---|
| Phase 1 | Monorepo Foundation & Project Setup | ✅ Completed |
| Phase 2 | Mobile Design System & Navigation | ✅ Completed |
| Phase 3 | Backend, Database & Authentication | 🔄 Planned |
| Phase 4 | Government Service Management | 📅 Planned |
| Phase 5 | Admin Dashboard Integration | 📅 Planned |
| Phase 6 | Office Directory & Service Journey | 📅 Planned |
| Phase 7 | AI Assistant & Smart Search | 📅 Planned |
| Phase 8 | Testing, Security & Deployment | 📅 Planned |

---

## ⚙️ Getting Started

### Prerequisites

Install the following tools before starting development:

- [Android Studio](https://developer.android.com/studio)
- [JDK 21](https://adoptium.net/)
- [Git](https://git-scm.com/)
- [Node.js](https://nodejs.org/) (LTS)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (for backend infrastructure)

### 1. Clone the Repository

```bash
git clone https://github.com/jihadjp/KajKothay.git
cd KajKothay
```

### 2. Open the Project

Open the cloned project directory in Android Studio and allow Gradle to synchronize.

### 3. Build the Project

On Windows PowerShell:

```powershell
.\gradlew.bat build
```

On Linux or macOS:

```bash
./gradlew build
```

### 4. Run the Android Application

Open the project in Android Studio, select the Android app run configuration, choose an Android emulator or connected device, and click **Run**.

### 5. Run the Admin Dashboard

```bash
cd admin
npm install
npm run dev
```

To create a production build:

```bash
npm run build
```

### 6. Run the Backend

Backend setup and database configuration instructions will be maintained in [SETUP.md](SETUP.md).

---

## 🌍 Platform Support

| Platform | Technology | Status |
|---|---|---|
| Android | Kotlin + Compose Multiplatform | Initial foundation |
| iOS | Kotlin Multiplatform + Compose Multiplatform | Target planned |
| Backend | Kotlin + Spring Boot | Initial foundation |
| Admin Web | React + TypeScript | Initial foundation |

**iOS Development Note:** iOS compilation, simulator testing, signing, and App Store distribution require macOS and Xcode.

---

## 🔐 Data Accuracy & Trust

KajKothay is designed around reliable public service information.

Our planned verification approach includes:

- Prefer official government sources.
- Record the source of service information.
- Maintain last-verified dates.
- Track content updates and revisions.
- Review important information before publishing.
- Clearly distinguish verified information from unverified or user-reported information.

AI-generated answers must rely on verified service information and must not invent government fees, eligibility rules, procedures, or application statuses.

---

## ⚖️ Important Disclaimer

KajKothay is an independent, privately developed citizen service navigation platform.

It is **not an official government application**, and it does not claim government ownership, endorsement, authorization, or affiliation.

Users should verify important requirements and application procedures through the relevant official government authorities before making decisions or submitting applications.

KajKothay does not replace official government portals or services.

---

## 🗺️ Future Roadmap

- Verified government service database
- Advanced Bengali and English search
- Life Event Assistant
- Office location and navigation
- Personalized service journey management
- Secure user authentication
- Admin content verification workflow
- AI-powered citizen assistance
- Nationwide service coverage
- Institutional and digital centre partnerships

---

## 🤝 Contributing

KajKothay is currently under active development.

Contribution guidelines will be published as the project matures.

If you would like to contribute:

1. Fork the repository.
2. Create a feature branch.
3. Implement your changes.
4. Test your changes.
5. Submit a Pull Request with a clear description.

Please discuss major architectural changes before submitting large contributions.

---

## 📄 License

The project's license and usage terms will be defined before public distribution.

Until a license is added to this repository, all rights are reserved by the project owner. Do not assume that the source code is open for unrestricted reuse.

---

## 👨‍💻 Project

**KajKothay — The Right Service. The Right Place. The Right Way.**

Built with the vision of making public services in Bangladesh easier to understand and access.

**Repository:** https://github.com/jihadjp/KajKothay

---

<p align="center">
  <b>Making public services simpler, one journey at a time. 🇧🇩</b>
</p>