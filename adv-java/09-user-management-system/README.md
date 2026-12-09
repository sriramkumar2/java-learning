# User Management System

A Java web application for user registration, login and viewing registered users. It is built with **Maven, Jakarta Servlets, JSP, JDBC (with the HikariCP connection pool) and MySQL**, and follows a simple **MVC + DAO** structure.

---

## What the Project Does

| Feature | Description |
|---|---|
| **User Registration** | New users sign up with name, email, phone, gender and password. The details are saved to the MySQL `users` table. |
| **Duplicate Email Check** | If an email is already registered, the user sees a friendly error message (this relies on a `UNIQUE` constraint on the `email` column). |
| **User Login** | Users log in with email and password. The password is checked against the stored BCrypt hash, and on success an `HttpSession` is created. |
| **Secure Password Storage** | Passwords are hashed with BCrypt (jBCrypt) before being saved. Plain-text passwords are never stored. |
| **Protected User List** | Only logged-in users can open the user list. Everyone else is sent back to the login page. |
| **Logout** | `/LogoutServlet` ends the session. |
| **Display Users** | Lists every registered user (ID, Name, Email, Phone, Gender) in an HTML table. Passwords are not shown. |
| **Connection Pooling** | Database connections are managed by HikariCP for better performance. |
| **External DB Config** | Database credentials and URL are kept in `db.properties`, which is loaded from the classpath. |

---

## Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Programming language |
| Maven | – | Build and dependency management (packaged as a `war`) |
| Jakarta Servlet API | 6.0.0 | Controllers (`@WebServlet`) |
| JSP | – | View layer (UI pages) |
| JDBC | – | Database access through `PreparedStatement` |
| HikariCP | 7.0.2 | JDBC connection pool |
| MySQL Connector/J | 9.4.0 | MySQL JDBC driver |
| SLF4J API | 2.0.7 | Logging facade (used by HikariCP) |
| jBCrypt | 0.4 | BCrypt password hashing |
| Apache Tomcat 10.1+ | – | Servlet container needed for Jakarta EE 10 |

---

## Project Structure

```
user-management-system/
├── pom.xml
└── src/main/
    ├── java/com/ashokit/
    │   ├── connection/
    │   │   ├── ConnectionFactory.java      # Builds the HikariCP DataSource from db.properties (classpath)
    │   │   ├── ConnectionFactoryTest.java  # Standalone check that the DB connection works
    │   │   └── Test.java                   # Exception-propagation practice class (not part of the app)
    │   ├── controller/
    │   │   ├── UserServlet.java            # /UserServlet: handles register and login (POST)
    │   │   ├── UserDisplayServlet.java     # /UserDisplayServlet: shows all users (GET, login required)
    │   │   └── LogoutServlet.java          # /LogoutServlet: ends the session (GET)
    │   ├── dao/
    │   │   └── UserDAO.java                # registerUser(), loginUser(), displayUsers()
    │   └── model/
    │       └── User.java                   # POJO: id, name, email, phone, gender, password
    ├── resources/
    │   └── db.properties                   # DB URL, username, password, driver
    └── webapp/
        ├── login.jsp                       # Login form, "Display Users" and Logout links (home page)
        ├── signup.jsp                      # Registration form
        └── displayUsers.jsp                # Table of registered users
```

---

## Architecture (MVC + DAO)

```
 Browser (JSP forms)
        │  POST /UserServlet (action=register | login)
        │  GET  /UserDisplayServlet, /LogoutServlet
        ▼
 Controller (Servlets) ──► DAO (UserDAO) ──► ConnectionFactory (HikariCP) ──► MySQL
        │
        └── forwards the result (msg / users list) back to a JSP view
```

- **Model**: `User` holds the user data.
- **View**: the JSP pages render forms, messages and the user table.
- **Controller**: `UserServlet` reads the hidden `action` parameter to choose between registration and login. `UserDisplayServlet` checks the session and then loads all users. `LogoutServlet` ends the session.
- **DAO**: `UserDAO` contains all the SQL, uses `PreparedStatement` (which protects against SQL injection) and try-with-resources.

---

## Request Flow

1. **Register**: `signup.jsp` → `POST /UserServlet` (`action=register`) → `UserDAO.registerUser()` → BCrypt-hash the password → `INSERT INTO users ...` → back to `signup.jsp` with a message.
2. **Login**: `login.jsp` → `POST /UserServlet` (`action=login`) → `UserDAO.loginUser()` → `SELECT ... WHERE email=?` → `BCrypt.checkpw()` → on success, create a new `HttpSession` → back to `login.jsp` with a message.
3. **Display**: the "Display Users" link → `GET /UserDisplayServlet` → session check (not logged in → `login.jsp`) → `UserDAO.displayUsers()` → `displayUsers.jsp` renders the table.

---

## Database Setup

Create the database and table. The column order matters because `UserDAO.displayUsers()` reads columns by index.

```sql
CREATE DATABASE ems_db;
USE ems_db;

CREATE TABLE users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    phone    VARCHAR(15)  NOT NULL,
    gender   VARCHAR(10)  NOT NULL,
    password VARCHAR(255) NOT NULL   -- BCrypt hash (60 chars)
);
```

> **Note:** Rows created before BCrypt was added contain plain-text passwords and can no longer log in. Delete them (`DELETE FROM users;`) and register again.

Copy `src/main/resources/db.properties.example` to `src/main/resources/db.properties` and fill in your values. `db.properties` is git-ignored, so your credentials are never committed:

```properties
db.username=root
db.password=your_password
db.url=jdbc:mysql://localhost:3306/ems_db
db.driver=com.mysql.cj.jdbc.Driver
```

---

## How to Run

### Prerequisites
- JDK 21
- Maven 3.x
- MySQL 8.x
- Apache Tomcat 10.1 or newer (Jakarta namespace)

### Steps
1. Create the database and table (see above), then create `db.properties` from `db.properties.example`.
2. Build the WAR:
   ```bash
   mvn clean package
   ```
3. Deploy `target/user-management-system-0.0.1-SNAPSHOT.war` to Tomcat's `webapps/` folder, or run it from your IDE on a Tomcat server.
4. Open in a browser:
   ```
   http://localhost:8080/user-management-system-0.0.1-SNAPSHOT/login.jsp
   ```
5. (Optional) Run `ConnectionFactoryTest` as a Java application to check the DB connection.

---

## Future Enhancements

- Escape user-supplied values in JSPs (JSTL `<c:out>`) to prevent XSS.
- Add update and delete user operations (full CRUD).
- Add server-side validation (phone format, gender dropdown) and a `web.xml` welcome file pointing to `login.jsp`.
- Replace JSP scriptlets with JSTL/EL and add styling (CSS/Bootstrap).
- Add unit tests (JUnit) and proper logging instead of `printStackTrace()`.
