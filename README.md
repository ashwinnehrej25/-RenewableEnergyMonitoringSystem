🌱 Renewable Energy Management System

A Microservices-based Renewable Energy Management System developed using Java 21, Spring Boot, Spring Data JPA, H2 Database, REST APIs, and Spring Cloud API Gateway. The system manages renewable energy sources such as Solar Panels, Wind Turbines, and Battery Storage, and intelligently distributes power based on demand.

📌 Project Overview

The Renewable Energy Management System is designed to simulate a real-world renewable energy platform where energy generated from different renewable sources is monitored and distributed efficiently.

The application follows a Microservices Architecture, where each service is responsible for a specific task and communicates with other services through REST APIs.

The system allows users to:
🌞 Manage Solar Panel information
🌬️ Monitor Wind Turbine energy generation
🔋 Track Battery storage and charging status
⚡ Distribute power based on required demand
🔄 Communicate between services using RestTemplate
🌐 Access all services through an API Gateway
🏗️ System Architecture
                    Client
                      │
                      ▼
               API Gateway (8080)
                      │
      ┌───────────────┼────────────────┐
      │               │                │
      ▼               ▼                ▼
 Solar Service    Wind Service    Battery Service
   (8081)            (8082)           (8083)
      │               │                │
      └───────────────┼────────────────┘
                      ▼
          Distribution Service (8084)
🚀 Technologies Used
Technology	Version
Java	21
Spring Boot	3.x
Spring Web	Latest
Spring Data JPA	Latest
Spring Cloud Gateway	Latest
RestTemplate	Latest
H2 Database	Latest
Maven	3.x
IntelliJ IDEA	Latest
Postman	Latest
📂 Project Structure
Renewable-Energy-Management-System
│
├── api-gateway
│
├── solar-service
│
├── wind-service
│
├── battery-service
│
├── distribution-service
│
├── postman
│
└── README.md
🔧 Microservices
🌞 1. Solar Service

Port: 8081

Responsibilities
Register Solar Panels
View Solar Panels
Update Solar Panel Details
Delete Solar Panels
Get Solar Panel by ID
🌬️ 2. Wind Service

Port: 8082

Responsibilities
Register Wind Turbines
View Wind Turbines
Update Wind Turbine Details
Delete Wind Turbines
Get Wind Turbine by ID
🔋 3. Battery Service

Port: 8083

Responsibilities
Register Battery
View Battery Details
Update Battery Information
Delete Battery
Get Battery by ID
⚡ 4. Distribution Service

Port: 8084

Responsibilities
Collect Solar Energy Information
Collect Wind Energy Information
Collect Battery Information
Calculate Required Power Distribution
Save Distribution Details
View Distribution History

The Distribution Service communicates with the Solar, Wind, and Battery services using RestTemplate.

🌐 5. API Gateway

Port: 8080

The API Gateway acts as a single entry point for all client requests and routes them to the appropriate microservice.

🗄️ H2 Database Console

Each microservice uses its own H2 In-Memory Database.

Service	Port	H2 Console
Solar Service	8081	http://localhost:8081/h2-console
Wind Service	8082	http://localhost:8082/h2-console
Battery Service	8083	http://localhost:8083/h2-console
Distribution Service	8084	http://localhost:8084/h2-console
Login Details

Driver Class

org.h2.Driver
JDBC URL

Solar Service

jdbc:h2:mem:solar_db

Wind Service

jdbc:h2:mem:wind_db

Battery Service

jdbc:h2:mem:battery_db

Distribution Service

jdbc:h2:mem:distribution_db
Username
sa
Password

Leave blank.

📡 REST APIs
🌞 Solar Service
Method	Endpoint
POST	/solar-panels
GET	/solar-panels
GET	/solar-panels/{id}
PUT	/solar-panels/{id}
DELETE	/solar-panels/{id}
🌬️ Wind Service
Method	Endpoint
POST	/wind-turbines
GET	/wind-turbines
GET	/wind-turbines/{id}
PUT	/wind-turbines/{id}
DELETE	/wind-turbines/{id}
🔋 Battery Service
Method	Endpoint
POST	/battery
GET	/battery
GET	/battery/{id}
PUT	/battery/{id}
DELETE	/battery/{id}
⚡ Distribution Service
Method	Endpoint
POST	/distribution/balance?requiredPower=700
GET	/distribution
GET	/distribution/{id}
🔄 Service Communication

The Distribution Service communicates with the following services using RestTemplate:

Solar Service
Wind Service
Battery Service

Based on the available power from each source, the Distribution Service calculates and stores the final power distribution.

✅ Features
Microservices Architecture
RESTful APIs
CRUD Operations
Layered Architecture
DTO Pattern
Spring Data JPA
H2 Database
REST API Communication
API Gateway Routing
Exception Handling
📮 API Testing

All APIs were tested successfully using Postman.

Example:

Calculate Power Distribution

POST

http://localhost:8084/distribution/balance?requiredPower=700

Response

{
  "id": 1,
  "requiredPower": 700,
  "solarPowerUsed": 400,
  "windPowerUsed": 200,
  "batteryPowerUsed": 100,
  "message": "Power Distributed Successfully"
}
▶️ Running the Project
Step 1

Clone the repository.

git clone https://github.com/your-username/Renewable-Energy-Management-System.git
Step 2

Open all microservices in IntelliJ IDEA.

Step 3

Run the services in the following order:

Solar Service (8081)
Wind Service (8082)
Battery Service (8083)
Distribution Service (8084)
API Gateway (8080)
Step 4

Access the H2 Console or test the APIs using Postman.

📈 Future Enhancements
Eureka Service Discovery
Spring Security with JWT Authentication
Docker Containerization
Kubernetes Deployment
Prometheus Monitoring
Grafana Dashboard
CI/CD with GitHub Actions
👨‍💻 Author

212225220014

K. Ashwin Nehrej

B.Tech – Information Technology

Saveetha Engineering College
