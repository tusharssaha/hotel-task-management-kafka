# 🏨 Hotel Management System (Spring Boot + Kafka + Multi-Module)
📌 Project Overview

This is a Spring Boot Multi-Module Hotel Management System using Apache Kafka for event-driven communication between departments.

The system allows a Manager to assign tasks to different hotel departments. Each department consumes messages from its respective Kafka topic using consumer groups.

### 🏗 Architecture Overview
- Multi-module Maven project
- Event-driven architecture
- Kafka-based communication
- Independent department services
- Scalable consumer groups

---
### 📂 Project Structure

hotel-management-system/
│
├── pom.xml (Parent)
│
├── common/                          # Shared DTOs, Enums, Constants
│
├── user-service/                    # User Registration & Roles
│
├── manager-service/                 # Produces Kafka messages
│
├── housekeeping-service/            # Cleaning staff consumer
│
├── electrical-maintenance-service/  # Electrical staff consumer
│
├── plumbing-service/                # Plumbing staff consumer
│
├── roomservice-service/             # Room service consumer
│
├── security-service/                # Security consumer
│
├── laundry-service/                 # Laundry consumer
│
└── it-support-service/              # IT support consumer
---
### 🏢 Operational Departments (Sections)

Each department runs as an independent service and consumes messages from its own Kafka topic.

---
##### 1️⃣ Housekeeping Service

_Handles:_
- Room cleaning
- Linen replacement
- Sanitization
- Mini-bar refill

*Kafka Topic:*  housekeeping-topic

*Consumer Group:* housekeeping-group

---
##### 2️⃣ Electrical Maintenance Service

_Handles:_
- Power issues
- AC repair
- Lighting repair
- Switchboard faults

*Kafka Topic:*  electrical-maintenance-topic

*Consumer Group:* electrical-group

---
##### 3️⃣ Plumbing Service

_Handles:_
- Water leakage
- Bathroom issues
- Pipe repairs
- Drain blockage

*Kafka Topic:*  plumbing-topic

*Consumer Group:* plumbing-group

---
##### 4️⃣ Room Service

_Handles:_
- Food delivery
- Extra amenities
- Beverage orders

*Kafka Topic:* roomservice-topic

*Consumer Group:* roomservice-group

---
##### 5️⃣ Security Service

_Handles:_
- Emergency situations
- Access control
- Suspicious activity
- Lost & found

*Kafka Topic:* security-topic

*Consumer Group:* security-group

---
##### 6️⃣ Laundry Service

_Handles:_
- Clothes washing
- Ironing service
- Express laundry

*Kafka Topic:* laundry-topic

*Consumer Group:* laundry-group

---
##### 7️⃣ IT Support Service

_Handles:_
- WiFi issues 
- Smart TV problems 
- Card access system 
- POS issues

*Kafka Topic:*  it-support-topic

*Consumer Group:* it-support-group

---
#### 👤 User Roles

The system supports different roles:

- MANAGER
- HOUSEKEEPING_STAFF 
- ELECTRICAL_STAFF 
- PLUMBING_STAFF 
- ROOM_SERVICE_STAFF 
- SECURITY_STAFF 
- LAUNDRY_STAFF
- IT_SUPPORT_STAFF