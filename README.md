#MuixenchERP

MuixenchERP is a desktop ERP application developed in Java for managing clients, orders, deliveries, reminders and business information from a single interface.

The project was created as a personal development project while studying Higher Technician in Multiplatform Application Development (DAM), with the goal of applying and improving software development skills through a progressively evolving real-world application.

The application is currently in version 1.2.0.

#📋 About the project

MuixenchERP is designed to provide a simple and organized environment for managing client-related information and monitoring ongoing work.

The project has evolved progressively through different versions, incorporating new functionality, architectural improvements, bug fixes and interface refinements.

The current version focuses on improving the application's internal architecture and user experience through:

Advanced client search and filtering.
Dashboard-based business monitoring.
Statistics and reminders.
User authentication and role management.
Separation between the graphical interface and business logic.
Improved and reusable GUI components.


#✨ Features
Client and order management
Create, edit and delete clients.
Manage order information and requested services.
Track order status:
PENDING
DELIVERED
CANCELLED
Track expected and final delivery dates.
Automatic status update when a final delivery date is registered.
Advanced search
Advanced filtering system replacing the previous basic search bar.
Filter clients using different order and client-related criteria.
Display filtered results directly in the main client table.
Dashboard

The dashboard provides an overview of the current business activity, including:

Total number of clients.
Pending orders.
Delivered orders.
Cancelled orders.
Deliveries scheduled for today.
Deliveries scheduled during the current week.
Upcoming deliveries.
Delayed orders.
Pending reminders.
Statistics
Dedicated statistics section integrated into the main application.
Statistics are automatically refreshed when the underlying information changes.
Reminders
Dedicated reminders section.
Display of pending reminders.
Identification of urgent reminders.
Automatic update of reminder counters.
User management
User registration and authentication.
Email verification through validation tokens.
Password hashing.
User roles:
ADMINISTRATOR
USER
Administrator-only user management.
Protection against deleting the currently logged-in user.
Protection against deleting the last administrator account.
Graphical interface
Desktop interface developed with Java Swing.
Reusable UI components and internal GUI APIs.
Centralized styling and sizing utilities.
Tab-based main interface.
Dedicated sections for:
Dashboard
Clients
Statistics
Reminders
Improved layout and component positioning across login, registration and verification windows.


#🛠️ Technologies
Programming language
Java
Frameworks and libraries
Spring Boot
Spring Data JPA
Hibernate ORM
Lombok
Database
MySQL
phpMyAdmin
Build and dependency management
Apache Maven
GUI
Java Swing
Development tools
IntelliJ IDEA
Git
GitHub


#🏗️ Architecture

The project follows a layered architecture designed to separate responsibilities between the different parts of the application.

GUI
 │
 ▼
Services
 │
 ▼
Repositories
 │
 ▼
Database

The application also uses DTOs and reusable internal APIs to reduce coupling between the graphical interface and the business logic.

Main layers

GUI

Responsible for displaying information and handling user interaction.

Services

Contain the application's business logic and validation rules.

Repositories

Handle persistence and communication with the database through Spring Data JPA.

DTOs

Used to transfer structured data between different parts of the application when required.

Entities

Represent the application's persistent domain objects.


#🔐 Security and validation

MuixenchERP includes several validation and security mechanisms:

Password hashing.
Email verification tokens.
Unique username and email validation.
Login credential validation.
Account verification before authentication.
Role-based access to user management.
Protection against deleting the last administrator.
Protection against deleting the currently logged-in account.


#📸 Screenshots

### Login, Sign Up and Verification

![MuixenchERP ](screenshoots/login)
![MuixenchERP ](screenshoots/SignUp)

### Dashboard

![MuixenchERP Dashboard](screenshots/dashboard.png)

### Client management

![MuixenchERP Client Management](screenshots/clients.png)
![MuixenchERP Client Management](screenshoots/ClientForm.png)
![MuixenchERP Client Management](screenshoots/ClientForm2.png)

### Statistics

![MuixenchERP Insights](screenshots/insights.png)
![MuixenchERP Insights](screenshoots/insights2.png)

### User management

![MuixenchERP User Management](screenshots/users.png)

Screenshots will be updated as the project continues to evolve.


#📦 Version history
v1.2.0 — Dashboard and GUI improvements

The current version introduces major improvements to both the application's architecture and user interface.

Added
Advanced search filters.
Internal API for separating GUI and business logic.
Functional dashboard.
Main application tabs.
Delivery monitoring.
Reminder counters and dedicated reminder tab.
Changed
Large-scale GUI refactoring.
Statistics and reminders migrated into dedicated tabs.
Removal of the previous statistics and reminders buttons.
Improved user permission management.
Improved form layouts and component positioning.
Fixed
Fixed hourly service total price displaying 0.
Fixed duplicated records when modifying existing data.
Fixed unauthorized users being able to manage system users.
Fixed order status not being updated correctly when a final delivery date was entered.
Fixed delayed order counting.
Fixed several login, registration and verification form layout issues.

For the complete version history, see CHANGELOG.md.


#🚀 Roadmap
v1.2.1 — Data export

Planned export functionality:

CSV export

Excel / LibreOffice Calc export

PDF export

Future versions may introduce additional functionality related to reporting, business analysis and application expansion.


#🎓 Project background

MuixenchERP is a personal project developed as part of my learning process in Multiplatform Application Development (DAM).

The project is intended to provide practical experience with:

Object-oriented programming.
Database persistence.
ORM technologies.
Spring Boot.
Spring Data JPA.
GUI development.
Software architecture.
Application security.
Git and version control.
Progressive software development and refactoring.

Rather than being a static academic exercise, the application is continuously developed and improved through versioned releases.


#👨‍💻 Author

Arnau Muixench Casas-Salat

GitHub: @ArnauMuixench

📄 License

This project is currently developed as a personal portfolio and learning project.
