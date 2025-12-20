# Database Columns Reference 📋

This document lists all database tables (JPA entities) and their columns/fields so the frontend team can map and consume data consistently.

> Note: Column names below are presented as field names in the JPA entities and the expected physical column names (Spring Boot/Hibernate default usually converts camelCase to snake_case). Where a join column is used, the explicit column name is shown.

---

## 1) users (entity: `User`) ✅
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) | Primary key
| `email` | `email` | String (unique, not null) | User identity/email
| `password` | `password` | String (not null) | Stored hashed — do NOT expose in frontend
| `full_name` (entity field: `fullName`) | `fullName` | String (not null) | Display name
| `role` | `role` | Enum (`ROLE_ADMIN`, `ROLE_LIBRARIAN`, `ROLE_USER`) | Stored as string

---

## 2) books (entity: `Book`) ✅
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `title` | `title` | String |
| `isbn` | `isbn` | String |
| `publication_year` (entity field: `publicationYear`) | `publicationYear` | int |
| `quantity` | `quantity` | int |
| `author_id` | `author` | Long (FK → `authors.id`) |
| `category_id` | `category` | Long (FK → `category.id`) |

Frontend tip: Many APIs return nested author/category objects; if only ids are returned, use `authorId` and `categoryId`.

---

## 3) authors (entity: `Author`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `name` | `name` | String (not null) |
| `nationality` | `nationality` | String |
| `biography` | `biography` | String (length up to 2000) |

---

## 4) category (entity: `Category`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `name` | `name` | String (unique, not null) |

Note: Table is named `category` (singular).

---

## 5) book_borrowers (entity: `BookBorrower`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `person_id` | `person` | Long (FK → `persons.id`) |
| `book_id` | `book` | Long (FK → `books.id`) |
| `borrow_date` | `borrowDate` | LocalDate | Date the book was borrowed
| `status` | `status` | String | Example values: `BORROWED`, `RETURNED`, etc.

---

## 6) persons (entity: `Person`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `full_name` (entity field: `fullName`) | `fullName` | String (not null) |
| `email` | `email` | String (unique, not null) |
| `phone_number` (entity field: `phoneNumber`) | `phoneNumber` | String (not null) |
| `village_id` | `village` | Long (FK → `village.id`) |

---

## 7) person_profile (entity: `PersonProfile`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `bio` | `bio` | String |
| `person_id` | `person` | Long (FK → `persons.id`) |

---

## 8) village (entity: `Village`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `name` | `name` | String |
| `cell_id` | `cell` | Long (FK → `cell.id`) |

---

## 9) cell (entity: `Cell`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `name` | `name` | String |
| `sector_id` | `sector` | Long (FK → `sector.id`) |

---

## 10) sector (entity: `Sector`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `name` | `name` | String |
| `district_id` | `district` | Long (FK → `district.id`) |

---

## 11) district (entity: `District`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `name` | `name` | String (not null) |
| `province_id` | `province` | Long (FK → `province.id`) |

---

## 12) province (entity: `Province`)
| Column (DB) | Field (entity) | Type | Notes |
|---|---:|---|---|
| `id` | `id` | Long (PK, auto) |
| `name` | `name` | String (unique, not null) |

---

## General tips for frontend 🔧
- Do not expose `password` fields in API responses. Use DTOs/sanitized responses.
- For reference fields (e.g., `author`, `category`, `person`), APIs may return either the nested object or only the `_id`; confirm the endpoint contract and prefer stable keys like `id`, `name`, `email`.
- For date fields like `borrowDate`, use ISO 8601 strings in the API (e.g., `2025-12-20`) and parse on the frontend.
- Enum `role` is stored as strings like `ROLE_ADMIN`. Consider mapping them to frontend-friendly labels.

---

If you want, I can also:
- generate example JSON response shapes per endpoint ✅
- add a shorter CSV/JSON export of these columns for frontend import ✅

Would you like example API response DTOs or a machine-readable export next? ✨