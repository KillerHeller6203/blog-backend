# Blog Application (Spring Boot + JWT)

A simple blog backend built with **Spring Boot**, featuring:

- JWT Authentication (Login & Secure Endpoints)
- Category & Tag Management
- Post Management (Drafts & Published)
- Filtering posts by category or tag
- RESTful API with Spring Data JPA

---

## Features
- **Authentication**
  - Login with email & password
  - JWT-based token authentication
- **Posts**
  - Create, update, delete posts
  - Support for `DRAFT` and `PUBLISHED` statuses
  - Filter by category or tag
- **Categories**
  - Create, list, delete categories
- **Tags**
  - Create, list, delete tags
- **Error Handling**
  - Proper `400/401/403/404` responses

---

## Tech Stack
- **Backend:** Spring Boot 3, Spring Security, JWT
- **Database:** PostgreSQL / MySQL / H2 (configure in `application.properties`)
- **ORM:** Spring Data JPA, Hibernate
- **Build Tool:** Maven

---

## Project Structure
src/
├── main/java/com/rickzzy/blog
│ ├── controllers # REST API Controllers
│ ├── domain # Entities & DTOs
│ ├── repositories # Spring Data JPA Repos
│ ├── security # JWT & Security Config
│ ├── services # Business Logic
│ └── config # Spring Config
└── resources
├── application.properties
└── schema.sql / data.sql (optional)


---

##  API Endpoints

### Auth
- `POST /api/v1/auth/login` → Login & get token

### Categories
- `GET /api/v1/categories` → List all categories
- `POST /api/v1/categories` → Create category (JWT required)
- `DELETE /api/v1/categories/{id}` → Delete category (JWT required)

### Tags
- `GET /api/v1/tags` → List all tags
- `POST /api/v1/tags` → Create tags (JWT required)
- `DELETE /api/v1/tags/{id}` → Delete tag (JWT required)

### Posts
- `GET /api/v1/posts` → List published posts
- `POST /api/v1/posts` → Create post (JWT required)
- `GET /api/v1/posts/{id}` → Get single post
- `PUT /api/v1/posts/{id}` → Update post (JWT required)
- `DELETE /api/v1/posts/{id}` → Delete post (JWT required)

---

## ▶Running the Project
1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/blog.git
2. Navigate into the project:
   cd blog
3. Run with Maven:
   ./mvnw spring-boot:run -D"spring-boot.run.jvmArguments=-Duser.timezone=Asia/Kolkata"
4. Test APIs in Postman at:
   http://localhost:8080/api/v1

## Example Login

Request:
{
  "email": "user@test.com",
  "password": "password"
}
Response:
{
  "token": "eyJhbGciOiJIUzI1...",
  "expiresIn": 86400
}
Use the token in Authorization Header:
Authorization: Bearer <your_token>


