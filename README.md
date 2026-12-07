# **Poll Service – Spring Boot Microservice** 

A RESTful backend microservice built with **Java, Spring Boot, and H2 Database** , responsible for managing multiple-choice poll questions, storing user responses, and generating statistics based on submitted answers. 

The Poll Service communicates with the User Service through REST APIs to validate registered users before accepting their answers. 

# **Features** 

# **Poll Questions Management (CRUD)** 

- Create multiple-choice poll questions with four answer options. 

- Retrieve a specific question by ID. 

- Retrieve all available questions. 

- Update existing questions. 

- Delete poll questions and their associated answers. 

# **User Answers Management** 

- Submit answers to poll questions. 

- Validate user registration through the User Service. 

- Store each user's selected answer. 

- Support users who answer only some of the available questions. 

- Support questions with no submitted answers. 

- Delete user answers when the associated user is deleted. 

# **Statistics & Reporting** 

- **Question Statistics:** Get the number of users who selected each answer option. 

- **Total Responses:** Get the total number of users who answered a specific question. 

- **User Answers:** Retrieve all questions answered by a specific user and their selected answers. 

- **User Response Count:** Get the total number of questions answered by a specific user. 

- **All Questions Statistics:** Retrieve all questions along with the number of users who selected each answer option. 

# **Technologies** 

- Java 

- Spring Boot 

- Spring Web (REST APIs) 

- JDBC / JdbcTemplate 

- H2 Database 

- Maven 

- OpenFeign / REST Client (for communication with User Service, if implemented) 

# **Architecture & Best Practices** 

- MVC architecture (Controller, Service, Repository). 

- Microservices architecture. 

- RESTful API communication between services. 

- DTOs for request and response handling. 

- Repository pattern for database operations. 

- Exception handling and input validation. 

- SQL foreign key constraints and data integrity. 

- Independent H2 database. 

# **Project Goal** 

To provide a poll management service that collects customer feedback, stores user responses, and generates meaningful statistics to help the company analyze customer preferences. 

