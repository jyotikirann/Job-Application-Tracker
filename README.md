# Job Application Tracker

A Java and MySQL-based application that helps users manage and track their job applications efficiently.

## Features
- Add new job applications
- View all saved applications
- Search applications by status
- Update application status
- Delete applications with confirmation
- Dashboard with application statistics
- Input validation
- Centralized database connection using JDBC

## Technologies Used
- Java
- MySQL
- JDBC
- IntelliJ IDEA
- MySQL Workbench

## Database
MySQL database: `job_tracker`

Table: `applications`

## Project Structure
- `DBConnection.java` – Handles database connectivity
- `AddApplication.java` – Adds applications
- `ViewApplications.java` – Displays applications
- `Main.java` – Searches applications
- `UpdateApplication.java` – Updates application status
- `DeleteApplication.java` – Deletes applications
- `Dashboard.java` – Displays application statistics
- `JobTrackerApp.java` – Main application menu

## How to Run
1. Install Java and MySQL.
2. Create a database named `job_tracker`.
3. Configure your local `config.properties` file with your MySQL credentials.
4. Add MySQL Connector/J to the project.
5. Run `JobTrackerApp.java`.

## Future Improvements
- Develop a web-based interface using HTML, CSS and JavaScript.
- Add user authentication.
- Generate application reports.

## Author
Developed as a Java and MySQL project.
