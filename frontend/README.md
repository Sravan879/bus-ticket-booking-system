# Bus Ticket Booking System (Conductor App)

This project is a Bus Ticket Booking System for a Bus Conductor.  
It includes booking + seat selection, booking list + boarding tracking, and an algorithm to generate an optimal boarding sequence.

---

## Tech Stack Used
- Backend: Java Spring Boot (Maven) + Spring Data JPA
- Frontend: React (Vite) + React Router
- Database: MySQL (MySQL Workbench)

# Setup & Execution Steps (Bus Ticket Booking System)

## Prerequisites
- Java 17+
- Maven
- Node.js 18+
- MySQL 8+ (MySQL Workbench)

---

## 1) Database Setup (MySQL Workbench)
1. Open MySQL Workbench and connect to your local MySQL instance.
2. Create database (optional, backend can create automatically as well):
```sql
CREATE DATABASE bus_booking;


## 2) Backend Setup & Run (Spring Boot)
Open terminal in project root and go to backend:
cd backend\bus-booking-backend

Update DB credentials in:
src/main/resources/application.properties

Example:
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

Run backend:
mvn spring-boot:run

Backend will run on:
http://localhost:8080


## 3) Frontend Setup & Run (React)
Open a new terminal and go to frontend:
cd frontend

Install dependencies:
npm install

Start frontend:
npm run dev

Frontend will run on (usually):
http://localhost:5173


## 4) Quick Execution Check

Start backend (Step 2) and keep it running.
Start frontend (Step 3) and open the shown URL.
Screen 1: Select date + mobile + seats → Confirm Booking (popup shows booking details).
Screen 2: Select date → booking list loads → use 📞 icon and "Mark Boarded" button.