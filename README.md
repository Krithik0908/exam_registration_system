# Exam Registration System - Spring Boot Application

A Spring Boot application for managing exam registration with a clean MVC architecture and blue-themed UI.

## Project Structure

```
exam-registration-system/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/exam/
│   │   │       ├── ExamRegistrationApplication.java
│   │   │       ├── entity/
│   │   │       │   ├── Course.java
│   │   │       │   └── User.java
│   │   │       ├── controller/
│   │   │       │   ├── AuthController.java
│   │   │       │   └── DashboardController.java
│   │   │       ├── service/
│   │   │       │   ├── CourseService.java
│   │   │       │   └── UserService.java
│   │   │       └── repository/
│   │   │           ├── CourseRepository.java
│   │   │           └── UserRepository.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css
│   │       │   └── js/
│   │       │       └── script.js
│   │       └── templates/
│   │           ├── index.html
│   │           ├── login.html
│   │           ├── register.html
│   │           ├── dashboard.html
│   │           └── course-details.html
│   └── test/
└── README.md
```

## Features

- **User Authentication**: Login and registration system with secure password handling
- **Course Management**: View available courses with filtering options
- **Responsive Design**: Blue-themed UI that adapts to different screen sizes
- **Enrollment Tracking**: Monitor course capacity and enrollment status
- **Search & Filter**: Find courses by semester, instructor, or keywords
- **Student Dashboard**: Personalized dashboard showing student information and available courses

## Technologies Used

- **Spring Boot 3.2.0**: Application framework
- **Spring Web**: Web development
- **Spring Data JPA**: Data access layer
- **Thymeleaf**: Template engine for views
- **H2 Database**: In-memory database for development
- **Lombok**: Reduce boilerplate code
- **Maven**: Build automation

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Any modern web browser

## Installation & Setup

1. **Clone or download the project**
   ```bash
   cd exam-registration-system
   ```

2. **Install dependencies and build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open your browser and navigate to: `http://localhost:8080`
   - The application will start with a landing page

## Application Flow

1. **Landing Page** (`/`)
   - Welcome screen with features overview
   - "Get Started" button directs to login

2. **Login Page** (`/login`)
   - Enter username and password
   - Link to registration for new users

3. **Registration Page** (`/register`)
   - Create new student account
   - Enter personal and academic information

4. **Dashboard** (`/dashboard`)
   - View available courses
   - Filter by semester or search by course name/code
   - See enrollment status and course details
   - Register for courses

5. **Course Details** (`/dashboard/course-details`)
   - Detailed course information
   - Enrollment progress
   - Register for the course

## API Endpoints

### Authentication
- `GET /` - Landing page
- `GET /login` - Login form
- `POST /login` - Process login
- `GET /register` - Registration form
- `POST /register` - Process registration
- `GET /logout` - Logout user

### Dashboard
- `GET /dashboard` - Main dashboard
- `GET /dashboard/filter` - Filter courses
- `GET /dashboard/course-details` - View course details

## Database Schema

### Users Table
- `id`: Primary key
- `username`: Unique username
- `password`: User password
- `email`: Email address
- `firstName`: First name
- `lastName`: Last name
- `studentId`: Student ID
- `enrollmentStatus`: Current enrollment status

### Courses Table
- `id`: Primary key
- `courseCode`: Course code (e.g., CS101)
- `courseName`: Course name
- `description`: Course description
- `credits`: Credit hours
- `semester`: Semester offered
- `capacity`: Maximum enrollment
- `enrolled`: Current enrollment
- `instructor`: Instructor name
- `schedule`: Class schedule
- `location`: Class location

## Sample Data

The application includes sample courses that are loaded on startup:
- CS101 - Introduction to Computer Science
- MATH201 - Calculus II
- ENG102 - English Composition
- PHY101 - Physics I
- CHEM101 - Chemistry I

## Default Login Credentials

Demo users are typically created during testing. You can register new users through the registration page.

## Configuration

Edit `src/main/resources/application.properties` to modify:
- Server port (default: 8080)
- Database settings
- Logging levels
- Thymeleaf cache settings

## Styling

The application features a professional blue theme:
- **Primary Blue**: #1e3a8a
- **Secondary Blue**: #3b82f6
- **Light Blue**: #dbeafe
- **Accent Color**: #0ea5e9

All styles are defined in `src/main/resources/static/css/style.css`

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Future Enhancements

- Password encryption with BCrypt
- Email verification for registration
- Course prerequisite checking
- Exam schedule management
- Grade tracking
- Advanced reporting features
- Multi-language support
- Mobile app integration

## Troubleshooting

### Port 8080 is already in use
- Change the port in `application.properties`: `server.port=8081`

### Data not persisting
- The application uses H2 in-memory database, data is reset on restart
- To persist data, configure a persistent database like MySQL or PostgreSQL

### Thymeleaf templates not loading
- Ensure templates are in `src/main/resources/templates/` directory
- Clear browser cache and hard refresh

## Support

For issues or questions, please refer to the Spring Boot documentation:
- Spring Boot: https://spring.io/projects/spring-boot
- Spring Data JPA: https://spring.io/projects/spring-data-jpa
- Thymeleaf: https://www.thymeleaf.org/

## License

This project is open source and available under the MIT License.

## Authors

Developed as a learning project for Spring Boot MVC architecture.

---

**Happy coding!** 🎓
