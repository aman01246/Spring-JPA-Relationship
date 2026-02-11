📘 JPA Relationship Project
📌 Project Overview

This project demonstrates different types of JPA Relationships using Spring Boot and Hibernate.

It includes:

✅ One-to-One Relationship

✅ One-to-Many Relationship

✅ Many-to-One Relationship

✅ Cascade Operations

✅ Orphan Removal

✅ Lazy & Eager Fetching

✅ JSON Managed & Back Reference handling

🏗️ Project Structure
📂 Entity Relationships
1️⃣ Employee Entity

One Employee has:

One AadharCard (One-to-One)

One PanCard (One-to-One)

Multiple Addresses (One-to-Many)

Multiple Projects (One-to-Many)

🔗 Relationship Diagram
🗄️ Database Tables
📌 employee3

id (PK)

name

aadhar_id (FK)

pancard_id (FK)

📌 aadharcard2

id (PK)

name

age

aadharNumber

📌 pancard2

id (PK)

name

expireDate

pancardNumber

📌 address2

id (PK)

city

state

country

employee_id (FK)

📌 project2

id (PK)

projectName

duration

employee_id (FK)

⚙️ Technologies Used

Java 17+

Spring Boot

Spring Data JPA

Hibernate

MySQL

Lombok

Jackson (JSON Serialization)
