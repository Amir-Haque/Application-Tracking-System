# 💼 Job Application Tracker

A clean, full-stack **Java Spring Boot web application** to track job applications — built with **Spring Boot 3**, **JPA (H2)**, and a **Bootstrap frontend**.

This project lets you add, update, delete, and filter job applications with a simple, intuitive interface — perfect for demonstrating backend, REST API, and full-stack integration skills.

---

## ⚙️ Tech Stack

- **Backend:** Spring Boot 3.5, Spring Data JPA, Spring Validation  
- **Frontend:** HTML5, CSS3, JavaScript, Bootstrap 5  
- **Database:** H2 (in-memory)  
- **Build Tool:** Maven  
- **Language:** Java 21  

---

## ✨ Features

✅ Add, edit, delete job applications  
✅ Track progress with multiple statuses (Applied → Interview → Offer → Rejected)  
✅ Search and filter by company or position  
✅ In-memory H2 database (auto-creates tables and inserts sample data)  
✅ REST API integrated with responsive Bootstrap frontend  
✅ Preloaded sample data (Google, Madhees, Amazon)  

---

## 📸 Screenshots

| Dashboard | H2 Database |
|------------|-------------|
| ![Dashboard](screenshots/dashboard.png) | ![Database](screenshots/demo.gif) |

---

## 🧠 API Overview

| Method | Endpoint | Description |
|--------|-----------|-------------|
| GET | `/api/applications` | Get all job applications |
| GET | `/api/applications/{id}` | Get a single application |
| POST | `/api/applications` | Create a new application |
| PUT | `/api/applications/{id}` | Update an existing application |
| DELETE | `/api/applications/{id}` | Delete an application |
| PATCH | `/api/applications/{id}/status` | Update status only |

---

## 🧩 Database

### Job Applications Table
| Column | Type | Description |
|--------|------|-------------|
| ID | Long | Primary Key |
| COMPANY | String | Company name |
| POSITION | String | Job title or role |
| STATUS | Enum | Current status (APPLIED, OFFER, REJECTED, etc.) |
| NOTES | String | Optional notes |
| CREATED_AT / UPDATED_AT | Timestamp | Auto-generated |

### Sample Data
```sql
INSERT INTO JOB_APPLICATIONS (COMPANY, POSITION, STATUS)
VALUES ('Google', 'Java Developer', 'APPLIED');
```

---

## 🧰 How to Run Locally

### Prerequisites
- Java 21 or later  
- Maven 3.x (or use your IDE’s built-in Maven)

### Steps
```bash
# 1. Clone this repository
git clone https://github.com/Amir-Haque/job-application-tracker.git
cd job-application-tracker

# 2. Run using Maven
mvn spring-boot:run

# or build a JAR
mvn clean package -DskipTests
java -jar target/job-application-tracker-0.0.1-SNAPSHOT.jar
```

Open your browser at 👉 **http://localhost:8080**

### H2 Database Console
URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
```
JDBC URL: jdbc:h2:mem:jobtracker
Username: sa
Password: (leave blank)
```

---

## 🚀 Future Enhancements

🔹 Add authentication and user login  
🔹 Export job applications to Excel / PDF  
🔹 Email notifications for application updates  
🔹 Deploy to Render / Railway for public demo  

---

## 👨‍💻 Author

**Amir Haque**  
Full-Stack Java Developer  
📍 Based in India  

---

## 📝 License
This project is licensed under the **MIT License** — feel free to use and modify it.
