
**Spring Boot Todo App**

A simple and clean Task Management application built using Spring Boot, Thymeleaf, MySQL, and Bootstrap.
This project is designed as a beginner-friendly CRUD application: add tasks, view them, mark them as complete, and delete them.

**Features**

Add new tasks

View all tasks

Mark a task as completed

Delete a task

Responsive UI using Bootstrap

MySQL database integration

MVC architecture using Spring Boot + Thymeleaf

**Technologies Used**

Java 24

Spring Boot 4

Spring MVC

Spring Data JPA

Hibernate

Thymeleaf

Bootstrap 5

MySQL Database

**Project Structure**
todoapp/
 ├── src/main/java/com/spring/todoapp
 │    ├── controller/TaskController.java
 │    ├── model/Task.java
 │    ├── repository/TaskRepository.java
 │    ├── service/TaskService.java
 │    └── TodoappApplication.java
 ├── src/main/resources
 │    ├── application.properties
 │    └── templates/task.html
 └── pom.xml

**Database Configuration (MySQL)**

Update your credentials inside application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/todo-app
spring.datasource.username=root
spring.datasource.password=your-password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

**Run the Application**

Make sure MySQL is running, then execute:

mvn spring-boot:run


The app will start on:

👉 http://localhost:8080/
