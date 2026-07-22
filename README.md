# 🌱 Renewable Energy Management System

> A Spring Boot Microservices project for managing renewable energy generation, battery storage, and intelligent power distribution.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![H2](https://img.shields.io/badge/Database-H2-blue)
![License](https://img.shields.io/badge/License-Educational-yellow)

---

## 📖 Overview

The **Renewable Energy Management System** is a microservices-based application built using **Spring Boot**. It simulates a smart renewable energy ecosystem by managing **Solar Panels**, **Wind Turbines**, **Battery Storage**, and **Power Distribution**.

The services communicate using **RestTemplate**, making the project a practical implementation of Spring Boot Microservices architecture.

---

## ✨ Features

- ☀️ Solar Panel Management
- 🌬️ Wind Turbine Management
- 🔋 Battery Management
- ⚡ Intelligent Power Distribution
- 🚨 Fault Detection
- 📊 Daily Energy Report Generation
- 🔌 Battery Charging
- 🔋 Battery Discharging
- 🔄 REST API Communication using RestTemplate
- 💾 H2 Database Integration
- ⚠️ Custom Exception Handling

---

## 🏗️ Architecture

```
                API Gateway
                     │
 ┌────────────┬────────────┬────────────┬─────────────┐
 │            │            │            │
 ▼            ▼            ▼            ▼
Solar      Wind       Battery     Distribution
Service    Service     Service       Service
```

---

## 🛠️ Tech Stack

| Technology | Used |
|------------|------|
| Java | 21 |
| Spring Boot | ✔ |
| Spring Web | ✔ |
| Spring Data JPA | ✔ |
| H2 Database | ✔ |
| Maven | ✔ |
| RestTemplate | ✔ |
| IntelliJ IDEA | ✔ |
| Postman | ✔ |

---

# 📂 Project Structure

```
Renewable-Energy-Management-System
│
├── Solar-Service
├── Wind-Service
├── Battery-Service
├── Distribution-Service
└── API-Gateway
```

---

# 🚀 Microservices

## ☀️ Solar Service

- Create Solar Panel
- View Solar Panels
- Update Solar Panel
- Delete Solar Panel
- Retrieve Faulty Solar Panels

---

## 🌬️ Wind Service

- Create Wind Turbine
- View Wind Turbines
- Update Wind Turbine
- Delete Wind Turbine
- Retrieve Faulty Wind Turbines

---

## 🔋 Battery Service

- Create Battery
- View Batteries
- Update Battery
- Delete Battery
- Retrieve Faulty Batteries
- Charge Battery
- Discharge Battery

---

## ⚡ Distribution Service

- Intelligent Power Distribution
- Generate Daily Report
- View Distribution Records

---

# 📡 REST APIs

## Solar Service

| Method | Endpoint |
|---------|----------|
| POST | `/solar-panels` |
| GET | `/solar-panels` |
| GET | `/solar-panels/{id}` |
| PUT | `/solar-panels/{id}` |
| DELETE | `/solar-panels/{id}` |
| GET | `/solar-panels/faults` |

---

## Wind Service

| Method | Endpoint |
|---------|----------|
| POST | `/wind-turbines` |
| GET | `/wind-turbines` |
| GET | `/wind-turbines/{id}` |
| PUT | `/wind-turbines/{id}` |
| DELETE | `/wind-turbines/{id}` |
| GET | `/wind-turbines/faults` |

---

## Battery Service

| Method | Endpoint |
|---------|----------|
| POST | `/battery` |
| GET | `/battery` |
| GET | `/battery/{id}` |
| PUT | `/battery/{id}` |
| DELETE | `/battery/{id}` |
| GET | `/battery/faults` |
| PUT | `/battery/{id}/charge?amount=20` |
| PUT | `/battery/{id}/discharge?amount=20` |

---

## Distribution Service

| Method | Endpoint |
|---------|----------|
| POST | `/distribution/balance?requiredPower=500` |
| GET | `/distribution` |
| GET | `/distribution/{id}` |
| GET | `/distribution/report` |

---

# 💾 Database

The project uses **H2 Database** for development.

| Service | H2 Console |
|----------|------------|
| Solar | `http://localhost:8081/h2-console` |
| Wind | `http://localhost:8082/h2-console` |
| Battery | `http://localhost:8083/h2-console` |
| Distribution | `http://localhost:8084/h2-console` |

---

# ▶️ Getting Started

### Clone the repository

```bash
git clone https://github.com/your-username/Renewable-Energy-Management-System.git
```

### Navigate to the project

```bash
cd Renewable-Energy-Management-System
```

### Run the Services

Start the services in the following order:

1. Solar Service
2. Wind Service
3. Battery Service
4. Distribution Service
5. API Gateway

---

# 📋 Sample Workflow

1. Register Solar Panels
2. Register Wind Turbines
3. Register Batteries
4. Detect Faulty Components
5. Charge or Discharge Batteries
6. Distribute Power Based on Demand
7. Generate Daily Energy Report

---

# 🌟 Future Enhancements

- Eureka Service Discovery
- Spring Cloud Config
- JWT Authentication
- Docker Support
- Kubernetes Deployment
- Monitoring Dashboard
- Notification Service

---

# 👨‍💻 Author

REG : 212225220014

**K. Ashwin Nehrej**

🎓 Information Technology  
🏫 Saveetha Engineering College

---
