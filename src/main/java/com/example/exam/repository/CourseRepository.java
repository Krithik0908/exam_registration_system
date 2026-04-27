package com.example.exam.repository;

import com.example.exam.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findBySemester(String semester);

    List<Course> findByInstructor(String instructor);

    @Query("SELECT c FROM Course c WHERE c.courseName LIKE %:searchTerm% OR c.courseCode LIKE %:searchTerm%")
    List<Course> searchCourses(@Param("searchTerm") String searchTerm);

    @Query("SELECT c FROM Course c WHERE c.enrolled < c.capacity")
    List<Course> findAvailableCourses();

}
