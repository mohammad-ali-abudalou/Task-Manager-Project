
---

# Full-Stack Task Management System ( Spring Boot & React )

A professional, modern, and secure **Full-Stack Application** built using **Spring Boot 3.4** for the backend and **React 19** with **Tailwind CSS v4** for the frontend. This system provides a seamless user experience for managing daily tasks with a robust security layer.

---

## System Architecture

This project follows a decoupled architecture, allowing the Frontend and Backend to communicate via a secure RESTful API.

### **Backend (Core Logic)**

* **Framework:** Spring Boot 3.4 & Java 21
* **Security:** Stateless authentication using **JWT (JSON Web Tokens)** & Spring Security
* **Database:** MySQL for persistent storage
* **Advanced Features:**
* **AOP Logging:** Custom Aspect to track method execution time
* **Soft Delete:** Archive tasks instead of permanent deletion
* **Global Error Handling:** Consistent API responses for all error scenarios



### **Frontend (User Interface)**

* **Framework:** React 19
* **Styling:** Tailwind CSS v4 for a modern, responsive design
* **State Management:** Modern React Hooks (useState, useEffect)
* **Communication:** Axios for asynchronous API calls

---

## Key Features

* **Secure Authentication:** User registration and login with encrypted passwords and JWT issuance
* **Task Lifecycle:** Create, Read, Update, and Archive (Soft-Delete) tasks
* **Responsive Dashboard:** Fully optimized for Mobile, Tablet, and Desktop
* **Real-time Feedback:** Instant UI updates and form validation for a smooth experience
* **Performance Monitoring:** Server-side logging for API performance auditing

---

## Installation & Setup

### **1. Backend Setup**

1. Navigate to the `/task-manager` directory.
2. Ensure you have **MySQL** running and a database named `task_manager_db` created.
3. Update `application.properties` with your database credentials.
4. Run the application:
```bash
mvn spring-boot:run

```



### **2. Frontend Setup**

1. Navigate to the `/task-manager-frontend` directory.
2. Install dependencies:
```bash
npm install

```


3. Start the development server:
```bash
npm start

```



---

## API Endpoints

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| POST | `/api/v1/auth/register` | User Registration | Public |
| POST | `/api/v1/auth/login` | User Login & JWT Issuance | Public |
| GET | `/api/v1/tasks` | Fetch All Active Tasks | Authenticated |
| POST | `/api/v1/tasks` | Create a New Task | Authenticated |
| PUT | `/api/v1/tasks/{id}` | Update Existing Task | Authenticated |
| DELETE | `/api/v1/tasks/{id}` | Archive (Soft-Delete) Task | Authenticated |

---

## 👤 Contact & Developer Info

**Mohammad Ali Abu-Dalou**

* **Mobile:** +962790132315
* **Email:** abudalou.mohammad@gmail.com
* **GitHub:** https://github.com/mohammad-ali-abudalou/
* **LinkedIn:** https://www.linkedin.com/in/mohammad-ali-abudalou/

---
