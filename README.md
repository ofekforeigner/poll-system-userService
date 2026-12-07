# **User Service – Spring Boot Microservice** 

A RESTful backend microservice built with **Java, Spring Boot, and H2 Database** , responsible for managing company customers and their personal information within the Poll System. 

The User Service provides CRUD operations for customer management and communicates with other microservices through REST APIs. 

# **Features** 

- **Create User:** Register new company customers. 

- **Get User:** Retrieve customer information by ID. 

- **Get All Users:** Retrieve all registered customers. 

- **Update User:** Modify existing customer information. 

- **Delete User:** Remove a customer from the system. 

- **User Validation:** Verify that a user is registered before allowing them to submit poll answers. 

- **Data Management:** Store customer information, including: 

   - Unique user ID 

   - First name 

   - Last name 

   - Email 

   - Age 

   - Address 

   - Joining date 

# **Technologies** 

- Java 

- Spring Boot 

- Spring Web (REST APIs) 

- JDBC / JdbcTemplate 

- H2 Database 

- Maven 

# **Architecture & Best Practices** 

- MVC architecture (Controller, Service, Repository). 

- RESTful API design. 

- DTOs for request and response handling. 

- Separation of responsibilities. 

- Exception handling and input validation. 

- Independent H2 database. 

# **Project Goal** 

To provide a centralized service for managing company customers and exposing user-related APIs to other microservices in the Poll System. 

