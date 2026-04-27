package com.example.exam.config;

import com.example.exam.entity.Course;
import com.example.exam.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CourseRepository courseRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize sample courses with Anna University subjects and Indian staff
        if (courseRepository.count() == 0) {
            // Odd Semester Courses
            courseRepository.save(new Course(
                    null,
                    "CS19101",
                    "Programming in Python",
                    "Introduction to Python programming: variables, data types, control structures, functions, and object-oriented concepts.",
                    3,
                    "Odd Semester",
                    30,
                    28,
                    "Dr. Rajesh Kumar",
                    "MWF 9:00 AM - 10:30 AM",
                    "Room 101"
            ));

            courseRepository.save(new Course(
                    null,
                    "CS19102",
                    "Data Structures and Algorithms",
                    "Arrays, linked lists, stacks, queues, trees, graphs, sorting, and searching algorithms.",
                    4,
                    "Odd Semester",
                    25,
                    20,
                    "Prof. Priya Sharma",
                    "TTh 10:00 AM - 11:30 AM",
                    "Room 205"
            ));

            courseRepository.save(new Course(
                    null,
                    "MA19101",
                    "Discrete Mathematics",
                    "Set theory, logic, combinatorics, graph theory, and matrix theory.",
                    4,
                    "Odd Semester",
                    35,
                    35,
                    "Dr. Vikram Singh",
                    "MWF 11:00 AM - 12:30 PM",
                    "Room 301"
            ));

            courseRepository.save(new Course(
                    null,
                    "CS19103",
                    "Digital Logic Design",
                    "Boolean algebra, combinational logic circuits, sequential logic, and microprocessors.",
                    4,
                    "Odd Semester",
                    30,
                    27,
                    "Prof. Anjali Verma",
                    "TTh 1:00 PM - 2:30 PM",
                    "Room 303"
            ));

            courseRepository.save(new Course(
                    null,
                    "PH19101",
                    "Physics I - Mechanics",
                    "Kinematics, dynamics, work, energy, momentum, and gravitation.",
                    4,
                    "Odd Semester",
                    40,
                    38,
                    "Dr. Mahesh Patel",
                    "MWF 1:00 PM - 2:30 PM",
                    "Lab Building A"
            ));

            // Even Semester Courses
            courseRepository.save(new Course(
                    null,
                    "CS19201",
                    "Object Oriented Programming",
                    "Classes, objects, inheritance, polymorphism, encapsulation, and SOLID principles.",
                    4,
                    "Even Semester",
                    35,
                    32,
                    "Prof. Sneha Gupta",
                    "TTh 3:00 PM - 4:30 PM",
                    "Lab Building B"
            ));

            courseRepository.save(new Course(
                    null,
                    "CS19202",
                    "Web Technologies",
                    "HTML, CSS, JavaScript, and web application development frameworks.",
                    3,
                    "Even Semester",
                    25,
                    22,
                    "Dr. Arjun Reddy",
                    "MWF 10:00 AM - 11:00 AM",
                    "Room 401"
            ));

            courseRepository.save(new Course(
                    null,
                    "MA19201",
                    "Probability and Statistics",
                    "Probability theory, distributions, hypothesis testing, regression analysis, and statistical inference.",
                    3,
                    "Even Semester",
                    30,
                    25,
                    "Prof. Deepa Nair",
                    "TTh 2:00 PM - 3:30 PM",
                    "Room 202"
            ));

            courseRepository.save(new Course(
                    null,
                    "CS19203",
                    "Database Management Systems",
                    "Relational databases, SQL, normalization, query optimization, and transaction management.",
                    4,
                    "Even Semester",
                    35,
                    35,
                    "Dr. Suresh Iyer",
                    "MWF 2:00 PM - 3:30 PM",
                    "Lab Building C"
            ));

            courseRepository.save(new Course(
                    null,
                    "CS19204",
                    "Operating Systems Concepts",
                    "Process management, memory management, file systems, and concurrency control.",
                    3,
                    "Even Semester",
                    40,
                    36,
                    "Prof. Meera Sundaram",
                    "TTh 11:00 AM - 12:30 PM",
                    "Room 501"
            ));
        }
    }
}
