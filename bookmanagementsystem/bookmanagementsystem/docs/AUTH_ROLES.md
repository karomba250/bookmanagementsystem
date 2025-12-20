# Authentication & Role-based Authorization (Admin, Librarian, User)

This document explains the role model, how to create users (signup and admin-create), and how to test role-restricted endpoints in the backend.

## Roles
- ROLE_ADMIN — full admin privileges
- ROLE_LIBRARIAN — librarian privileges (create/update resources)
- ROLE_USER — normal user (read-only access to most resources)

## Endpoints (auth)
- POST `/api/auth/signup` — public signup; creates a **ROLE_USER** account and returns a JWT.
  - Request: `{ "email","password","fullName" }`
  - Response: `{ "token": "<JWT>" }`

- POST `/api/auth/login` — public login; returns JWT on success.
  - Request: `{ "email","password" }`
  - Response: `{ "token": "<JWT>" }`

- POST `/api/auth/create` — **ADMIN only**; creates a user with a specified role and returns a token for the new user.
  - Request: `{ "email","password","fullName","role" }` where `role` may be `ADMIN`, `LIBRARIAN`, or `USER` (case-insensitive; `ROLE_` prefix also allowed)
  - Response: `{ "token": "<JWT>" }`

## Default admin user
- On application startup, if no users exist, a default admin is created:
  - email: `admin@example.com`
  - password: `admin123`
- Please change these credentials immediately in production or delete the default admin after first login.

## Example: create a librarian (admin-only)
1. Login as admin and get token: `POST /api/auth/login` => `{ "token": "<JWT>" }`.
2. Create librarian:
```
POST /api/auth/create
Authorization: Bearer <ADMIN_JWT>
Content-Type: application/json
{
  "email": "librarian@example.com",
  "password": "libpass",
  "fullName": "Librarian",
  "role": "LIBRARIAN"
}
```
Response: `{ "token": "<NEW_USER_JWT>" }` (token for the new librarian)

## How role checks are enforced
- Method level with `@PreAuthorize` (e.g. `@PreAuthorize("hasRole('ADMIN')")`).
- Example: `/books` POST/PUT require ADMIN or LIBRARIAN; DELETE requires ADMIN.
- All other endpoints are protected (authenticated) except `/api/auth/**`.

## Testing tips
- Use the `Authorization: Bearer <token>` header for all protected endpoints.
- For initial setup, use default admin to create more users and delete/change the default admin account.

## Where to inspect implementation
- Role enum: `src/main/java/rw/web/bookmanagementsystem/module/Role.java`
- User entity: `src/main/java/rw/web/bookmanagementsystem/module/User.java`
- Auth controller: `src/main/java/rw/web/bookmanagementsystem/controller/AuthController.java`
- Auth service: `src/main/java/rw/web/bookmanagementsystem/service/AuthService.java`
- Security config: `src/main/java/rw/web/bookmanagementsystem/security/SecurityConfig.java`
- JWT utils & filter: `src/main/java/rw/web/bookmanagementsystem/security/JwtUtil.java` and `JwtAuthenticationFilter.java`
- Default admin creation: `src/main/java/rw/web/bookmanagementsystem/DataloaderApplication.java`

---
If you'd like, I can:
- Add role-based annotations to more controllers (e.g., borrower endpoints) ✅
- Add OpenAPI/Swagger definitions marking role requirements for each endpoint ✅
- Add tests for role enforcement ✅

Which would you like next?