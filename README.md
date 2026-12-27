# Online Examination System

## About the Project

The Online Examination System is a backend application developed using Java and Spring Boot. I built this project from scratch to understand how backend applications work, how different components communicate, and how data is managed using a relational database.

The application provides separate functionalities for administrators and students. Administrators can manage examination questions, while students can register, log in, attempt multiple-choice questions, and submit their answers to receive their results.

## Features

### Admin
- Admin registration and login.
- Add new examination questions.
- View all available questions.
- Update existing questions.
- Delete questions.

### Student
- Student registration with name, email, password, and department.
- Student login.
- Retrieve registered student records.
- Submit answers for examination questions.
- Automatically calculate examination scores.
- View submitted answers and their corresponding correct answers.
- Save examination results in the database.

## Technology Stack

- **Language:** Java 21
- **Backend Framework:** Spring Boot
- **Database:** MySQL
- **ORM:** Hibernate
- **Data Access:** Spring Data JPA
- **API:** REST APIs
- **Build Tool:** Maven
- **Other Tools:** Lombok, IntelliJ IDEA

## Project Structure

The project follows a layered structure to keep different responsibilities separate.

```text
src/main/java/com/Online/demo/
│
├── config/
│
├── controller/
│   ├── AdminController.java
│   ├── AuthController.java
│   ├── ExamController.java
│   └── QuestionController.java
│
├── dto/
│   ├── LoginRequest.java
│   ├── RegistrationRequest.java
│   ├── QuestionRequest.java
│   ├── SubmitExamRequest.java
│   └── ExamResultResponse.java
│
├── entity/
│   ├── Admin.java
│   ├── Student.java
│   ├── Question.java
│   └── ExamResult.java
│
├── repository/
│   ├── AdminRepo.java
│   ├── StudentRepo.java
│   ├── QuestionRepo.java
│   └── ExamRepo.java
│
├── service/
│   ├── AdminService.java
│   ├── AuthService.java
│   ├── QuestionService.java
│   └── ExamResultService.java
│
└── DemoApplication.java
```

## How It Works

1. An administrator registers or logs in.
2. The administrator adds examination questions along with four options and the correct answer.
3. Students register using their details and log in.
4. The application provides REST endpoints to retrieve examination questions.
5. Students submit their selected answers along with the question IDs.
6. The backend compares submitted answers with the correct answers stored in the database.
7. The system calculates the score and saves the examination result.
8. The result response contains the student's ID, score, total questions, submitted answers, and correct answers.

## API Endpoints

### Admin APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/adminRegi/adminSignUp` | Register admin |
| POST | `/api/adminRegi/adminSignin` | Admin login |

### Student APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register student |
| POST | `/api/auth/login` | Student login |
| GET | `/api/auth/allStudent` | Get all students |

### Question APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/question/add` | Add a question |
| GET | `/api/question` | Get all questions |
| PUT | `/api/question/{id}` | Update a question |
| DELETE | `/api/question/{id}` | Delete a question |

### Examination API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/exam/submit` | Submit answers and calculate result |

## What I Learned

While building this project from scratch, I gained practical experience with:

- Developing REST APIs using Spring Boot.
- Understanding Controller, Service, Repository, and Entity layers.
- Working with MySQL using Spring Data JPA and Hibernate.
- Performing CRUD operations.
- Using DTOs to transfer request and response data.
- Implementing business logic for examination scoring.
- Handling database relationships between students and examination results.
- Managing API responses using `ResponseEntity`.

## Future Improvements

- Implement secure password hashing and authentication.
- Add role-based authorization for administrators and students.
- Add exam duration and timer functionality.
- Implement pagination for questions and student records.
- Add more detailed examination history and performance reports.
- Write unit and integration tests.

---

**Note:** This project is a backend-focused learning project built independently to strengthen my understanding of Java, Spring Boot, REST APIs, and database operations.
