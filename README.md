# 🧩 Jersey + Hibernate REST API

A simple RESTful web service built using **Jersey (Jakarta RESTful Web Services)** and **Hibernate ORM**.  
The project demonstrates CRUD operations (Create, Read, Update, Delete) on a `StudentDetails` table using MySQL as the backend.

---

## 🚀 Features

✅ REST API with Jersey  
✅ ORM integration with Hibernate 6  
✅ MySQL Database  
✅ JSON & XML response formats  
✅ Supports `GET`, `POST`, `PUT`, and `DELETE` methods  
✅ Second-Level Caching using Ehcache  
✅ Compatible with **Java 23** and **Tomcat 10**

---


---

## ⚙️ Tech Stack

| Component | Technology Used |
|------------|----------------|
| Language | Java 23 |
| Framework | Jersey 3.1.3 (Jakarta RESTful Web Services) |
| ORM | Hibernate 6.4.4.Final |
| Database | MySQL 8+ |
| Server | Apache Tomcat 10.1.x |
| Caching | Ehcache 3.10 |
| Build Tool | Maven |

---

## 🧩 REST API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| `GET` | `/api/aliens` | Fetch all student records |
| `GET` | `/api/aliens/{marks}` | Fetch a student by marks |
| `POST` | `/api/aliens/a` | Create a new student record |
| `PUT` | `/api/aliens/update` | Update existing record (or insert if not found) |
| `DELETE` | `/api/aliens/{marks}` | Delete a student by marks |

---

## 🗄️ Database Configuration (MySQL)

Create a schema named **`tejesh`** in your MySQL server:
```sql
CREATE DATABASE tejesh;

<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">your_password</property>

## 🏗️ Project Structure
src/
└── main/
├── java/
│ └── com/example/rest/
│ ├── Alien.java
│ ├── AlienRepo.java
│ ├── AlienResources.java
│ ├── HibernateUtil.java
│ └── MyApplication.java
├── resources/
│ ├── hibernate.cfg.xml
│ └── ehcache.xml
└── webapp/
├── WEB-INF/
│ └── web.xml
└── index.html

