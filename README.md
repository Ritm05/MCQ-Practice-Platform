# MCQ Practice Platform

A web-based MCQ preparation platform built using Spring Boot, MySQL, and Thymeleaf for placement preparation.

## Features

* User registration and login
* Multiple subjects:

  * Java
  * OOP
  * DBMS
  * Python
  * Operating Systems
  * Computer Networks
  * Aptitude
* Randomized quiz generation
* Timer-based quiz
* Score calculation
* Answer review with:

  * Correct answers highlighted in green
  * Incorrect selected answers highlighted in red
* Previous attempt history
* Responsive Bootstrap interface

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Thymeleaf
* MySQL
* Bootstrap
* Maven

## How to Run

1. Clone the repository.

2. Create a MySQL database named `mcq_platform`.

3. Configure `application.properties` with your database credentials.

4. Run:

   mvn spring-boot:run

5. Open:

   http://localhost:8080

## Project Structure

src/
├── main/
│   ├── java/
│   ├── resources/
│   │   ├── templates/
│   │   └── application.properties
└── test/

## Future Improvements

* Password encryption using BCrypt
* User-specific attempt history
* Leaderboard and ranking system
* Difficulty-based quizzes
* Admin panel for managing questions
* Performance analytics dashboard
