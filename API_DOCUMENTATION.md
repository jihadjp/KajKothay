# KajKothay REST API Documentation

**Base URL:** `/api/v1`  
**Authentication:** HTTP Bearer Header (`Authorization: Bearer <accessToken>`)

---

## 1. Authentication Endpoints

### `POST /api/v1/auth/register`
Register a new user account.
- **Request Body:**
  ```json
  {
    "phone": "+8801712345678",
    "fullName": "Rahman Ahmed",
    "password": "SecretPassword123"
  }
  ```
- **Response (200 OK):**
  ```json
  {
    "success": true,
    "message": "User registered successfully",
    "data": {
      "accessToken": "eyJhbGci...",
      "refreshToken": "7a8b...",
      "tokenType": "Bearer",
      "user": { "id": 1, "phone": "+8801712345678", "fullName": "Rahman Ahmed", "isVerified": false, "roles": ["ROLE_USER"] }
    }
  }
  ```

### `POST /api/v1/auth/login`
Authenticate existing user or administrator.
- **Request Body:** `{ "phone": "+8801712345678", "password": "SecretPassword123" }`

### `POST /api/v1/auth/refresh`
Rotate refresh token and retrieve a new access token.
- **Request Body:** `{ "refreshToken": "7a8b..." }`

### `POST /api/v1/auth/logout` *(Authenticated)*
Revoke refresh tokens for the current session family.

---

## 2. Public Service & Category Endpoints

### `GET /api/v1/categories`
Retrieve all service categories.

### `GET /api/v1/services`
Retrieve services.
- **Query Parameters:** `search`, `category_id`, `status` (default: `VERIFIED`)

### `GET /api/v1/services/detail?id={id}`
Retrieve full details of a government service, including requirements, documents, fees, steps, sources, and verification audit history.

---

## 3. Public Office & Location Endpoints

### `GET /api/v1/offices`
Retrieve government office directory.
- **Query Parameters:** `division_id`, `district_id`, `upazila_id`

### `GET /api/v1/offices/detail?id={id}`
Retrieve office details with location coordinates and supported services.

### `GET /api/v1/locations/divisions`
### `GET /api/v1/locations/districts?division_id={id}`
### `GET /api/v1/locations/upazilas?district_id={id}`

---

## 4. Admin Dashboard & Verification Endpoints *(Authenticated)*

### `GET /api/v1/admin/dashboard/stats`
Retrieve real-time admin overview statistics.
- **Response Data:**
  - `statusCounts`: `{ TOTAL, VERIFIED, PENDING_REVIEW, DRAFT, NEEDS_UPDATE, REJECTED, ARCHIVED }`
  - `upcomingDeadlines`: Array of services with upcoming review dates
  - `recentServices`: Array of recently created/modified services
  - `recentActivities`: Verification decision log

### `POST /api/v1/admin/services`
Create or update government service entry (Status defaults to `DRAFT`).

### `POST /api/v1/admin/services/verify`
Approve or reject service verification status (`VERIFIED`, `REJECTED`, `NEEDS_UPDATE`).
- **Request Body:** `{ "serviceId": 1, "status": "VERIFIED", "comments": "Verified with official portal." }`
- **Rule:** Separation of duties enforced. Content editors cannot approve their own submissions (`created_by != reviewer_id`).

### `POST /api/v1/admin/categories`
Create service category.

### `POST /api/v1/admin/offices`
Create government office entry with contact info and coordinates.
