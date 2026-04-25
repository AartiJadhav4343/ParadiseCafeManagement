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
