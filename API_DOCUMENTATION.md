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

## 3. Smart Search & AI Assistant Endpoints *(Public)*

### `GET /api/v1/ai/search?q={query}`
Smart search supporting Bangla, English, and Banglish ("jonmo nibondhon", "passport renewal") with synonym normalization and category filtering.
- **Response Data:**
  - `query`: Query string
  - `resultsCount`: Number of matching verified service records
  - `services`: Array of verified service records
  - `suggestions`: Array of recommended search query pills

### `POST /api/v1/ai/chat`
Conversational AI Assistant query executing grounded database retrieval of `VERIFIED` services.
- **Request Body:** `{ "message": "পাসপোর্ট করতে কী কী লাগবে?" }`
- **Response Data:**
  - `answer`: Grounded conversational reply strictly based on retrieved records
  - `grounded`: `true`
  - `relevantServices`: Array of referenced verified services with official source URLs
  - `followUps`: Recommended follow-up query suggestions
  - `disclaimer`: Platform disclaimer string

---

## 4. Public Office & Location Endpoints

### `GET /api/v1/offices`
Retrieve government office directory.
- **Query Parameters:** `division_id`, `district_id`, `upazila_id`

### `GET /api/v1/offices/detail?id={id}`
Retrieve office details with location coordinates and supported services.

### `GET /api/v1/locations/divisions`
### `GET /api/v1/locations/districts?division_id={id}`
### `GET /api/v1/locations/upazilas?district_id={id}`

---

## 5. Admin Dashboard & Verification Endpoints *(Authenticated)*

### `GET /api/v1/admin/dashboard/stats`
Retrieve real-time admin overview statistics.

### `POST /api/v1/admin/services`
Create or update government service entry (Status defaults to `DRAFT`).

### `POST /api/v1/admin/services/verify`
Approve or reject service verification status (`VERIFIED`, `REJECTED`, `NEEDS_UPDATE`). Enforces separation of duties (`created_by != reviewer_id`).

### `POST /api/v1/admin/categories`
Create service category.

### `POST /api/v1/admin/offices`
Create government office entry with contact info and coordinates.
