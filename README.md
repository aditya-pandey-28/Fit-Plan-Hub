FitPlanHub

FitPlanHub is a full-stack fitness marketplace application that connects trainers with athletes through a secure and structured platform. Trainers can create and sell workout plans, while users can explore, purchase, and unlock premium fitness content.
This project showcases seamless integration between a Java Spring Boot backend and a modern, responsive frontend, with strong focus on role-based access control and content visibility based on purchase status.

Project Overview
FitPlanHub is designed to simulate a real-world digital marketplace. It implements authentication, authorization, and conditional rendering to ensure that users only access content they are entitled to.
The application clearly separates trainer (seller) and user (buyer) workflows, providing tailored dashboards and experiences for each role.

Key Features
  Role-Based Access Control
    Separate dashboards and permissions for Trainers and Users, ensuring secure and organized access.
  
  Content Paywall System
    Workout plans remain locked until a user completes a simulated purchase, after which premium content becomes visible.
  
  Trainer Dashboard
    Trainers can create, update, price, and publish workout plans through a dedicated interface.
  
  Modern & Responsive UI
    Built with Tailwind CSS, featuring a dark-mode theme and glassmorphism-inspired design for a clean, modern look.
  
  Database Persistence
    All user data, workout plans, and purchase states are stored securely using MySQL with Spring Data JPA.

Tech Stack
  Backend: Java 17, Spring Boot (Spring Web, Spring Data JPA)
  Database: MySQL
  Frontend: HTML5, Thymeleaf, Tailwind CSS
  Build Tool: Maven

How to Run the Project
  Clone the Repository
  Download or clone the project to your local system.
  Set Up the Database
  Create a MySQL database named fitplanhub
  Update your MySQL credentials in
  src/main/resources/application.properties
  Run the Application
  Open the project in IntelliJ IDEA
  Run the FitPlanHubApplication.java file

Access the Application
Open your browser and go to:
http://localhost:8080
