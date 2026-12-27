
# End-to-End DevOps CI/CD Pipeline

## Project Overview

This project demonstrates an end-to-end CI/CD pipeline
for building, testing, analyzing, storing and deploying
a Java web application.

## Technology Stack

- Java 17
- Apache Maven
- Git and GitHub
- Jenkins
- SonarQube
- Nexus Repository
- AWS S3
- Apache Tomcat

## Application Features

- Java Servlet-based health endpoint
- JSP-based home page
- Maven WAR packaging
- JUnit test integration
- CI/CD automation (planned)

## Project Structure

devops-cicd-pipeline/
|
|-- src/
|   |-- main/
|   |   |-- java/com/devops/
|   |   |   |-- HealthServlet.java
|   |   |-- webapp/
|   |       |-- index.jsp
|   |
|   |-- test/
|       |-- java/com/devops/
|           |-- HealthCheckTest.java
|
|-- pom.xml
|-- .gitignore
|-- README.md

## Build Instructions

Prerequisites:
- Java 17
- Maven 3.9+

Build the application:

mvn clean package

## Build Artifact

target/devops-app.war

## Health Endpoint

/health

## CI/CD Pipeline

The planned pipeline will include:

1. Source code management using GitHub
2. Automated build using Jenkins and Maven
3. Code quality analysis using SonarQube
4. Artifact storage using Nexus
5. AWS S3 artifact backup
6. Application deployment on Tomcat

## Project Status

Day 1: Java Maven application created and pushed to GitHub.
