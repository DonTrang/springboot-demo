# spring-student-demo
Demo Spring Boot REST API for managing students.

## Defaults used
- Database name: `demo_spring`
- MySQL user: `root`
- MySQL password: `123456`
- App port: 8080
- Project artifactId: spring-student-demo

## How to run
1. Make sure MySQL is running and create database:
   ```sql
   CREATE DATABASE demo_spring;
   ```
2. Build & run with Maven:
   ```bash
   mvn spring-boot:run
   ```
3. Open `http://localhost:8080` to see the simple frontend.
