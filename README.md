# Paradise Cafe ☕

A full-stack cafe management system built with Spring Boot, MySQL, and Vanilla JavaScript. Features secure user authentication, role-based access, and menu management.
<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/118e8f59-ebc1-4571-838e-64220e729f64" />
<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/b827efc8-6042-47b0-a126-2b84f0c52eea" />
<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/33ad17c7-89e2-4ae9-90ad-58b840105029" />
<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/09e6b1b9-a874-4d34-863d-fd81a36f8042" />

### Demo
**Customer Login:** `customer@cafe.com` / `123456`  
**Admin Login:** `admin@cafe.com` / `Admin@123`

> Note: Register new users or insert admins directly in MySQL with BCrypt hash

### Features
- **Authentication:** Register & Login with BCrypt password encryption
- **Role-Based Access:** `CUSTOMER` and `ADMIN` roles with different dashboards
- **Security:** Passwords never exposed to frontend, CORS configured
- **Menu System:** CRUD operations for menu items
- **REST API:** Clean Spring Boot REST endpoints
- **Database:** MySQL with JPA/Hibernate

### Tech Stack
**Backend**  
- Java 17
- Spring Boot 3.x
- Spring Security + BCrypt
- Spring Data JPA
- MySQL 8.0
- Maven

**Frontend**  
- HTML5, CSS3, Vanilla JavaScript
- Fetch API for REST calls
- LocalStorage for session management

### Project Structure
paradise-cafe/
├── src/main/java/com/cafe/paradisecafe/
│   ├── controller/     # AuthController, MenuController
│   ├── entity/         # User, MenuItem
│   ├── repository/     # UserRepository, MenuRepository
│   ├── config/         # CorsConfig, SecurityConfig
│   └── dto/            # LoginRequest
├── src/main/resources/
│   └── application.properties
└── frontend/
    ├── login.html
    ├── customer/
    └── admin/


### API Endpoints
| Method | Endpoint | Description | Auth |
| --- | --- | --- | --- |
| POST | `/api/auth/register` | Register new user | No |
| POST | `/api/auth/login` | Login user | No |
| GET | `/api/menu` | Get all menu items | Yes |
| POST | `/api/menu` | Add menu item | Admin |

### Getting Started

**1. Clone the repo**
```bash
git clone https://github.com/yourusername/paradise-cafe.git
cd paradise-cafe


2. Setup MySQL Database
CREATE DATABASE paradise_cafe;
USE paradise_cafe;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'CUSTOMER'
);

3. Configure application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/paradise_cafe
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD:your_password}
spring.jpa.hibernate.ddl-auto=update


