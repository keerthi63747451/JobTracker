# JobTrack - Job Application Tracker

A web app to track job applications and their status.

## Features
- Add, edit and delete job applications
- Search by company name
- Filter by status (Applied, Interview, Offer, Rejected)
- Dashboard with count of applications by status
- Form validation for required fields

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- Thymeleaf
- MySQL
- Bootstrap 5

## How to Run
1. Install Java 17 or above and MySQL
2. Clone this repository
3. Set an environment variable named `DB_PASSWORD` with your MySQL password
4. If your MySQL username is not `root`, change it in `src/main/resources/application.properties`
5. Run `JobtrackerApplication.java`
6. Open `http://localhost:8080` in your browser
