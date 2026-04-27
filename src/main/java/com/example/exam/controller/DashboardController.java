package com.example.exam.controller;

import com.example.exam.entity.Course;
import com.example.exam.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final CourseService courseService;

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        // Check if user is logged in
        if (session.getAttribute("userId") == null) {
            return "redirect:/login";
        }

        // Get all courses
        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        model.addAttribute("user", session.getAttribute("user"));

        return "dashboard";
    }

    @GetMapping("/filter")
    public String filterCourses(@RequestParam(required = false) String semester,
                                @RequestParam(required = false) String search,
                                HttpSession session,
                                Model model) {
        // Check if user is logged in
        if (session.getAttribute("userId") == null) {
            return "redirect:/login";
        }

        String normalizedSemester = semester == null ? "" : semester.trim();
        String normalizedSearch = search == null ? "" : search.trim();

        List<Course> courses = courseService.getAllCourses();

        if (!normalizedSemester.isEmpty()) {
            courses = courses.stream()
                    .filter(course -> normalizedSemester.equalsIgnoreCase(course.getSemester()))
                    .toList();
        }

        if (!normalizedSearch.isEmpty()) {
            String searchLower = normalizedSearch.toLowerCase(Locale.ROOT);
            courses = courses.stream()
                    .filter(course -> course.getCourseCode().toLowerCase(Locale.ROOT).contains(searchLower)
                            || course.getCourseName().toLowerCase(Locale.ROOT).contains(searchLower)
                            || course.getInstructor().toLowerCase(Locale.ROOT).contains(searchLower))
                    .toList();
        }

        model.addAttribute("courses", courses);
        model.addAttribute("user", session.getAttribute("user"));
        model.addAttribute("selectedSemester", normalizedSemester);
        model.addAttribute("searchTerm", normalizedSearch);

        return "dashboard";
    }

    @GetMapping("/course-details")
    public String courseDetails(@RequestParam Long courseId,
                                HttpSession session,
                                Model model) {
        // Check if user is logged in
        if (session.getAttribute("userId") == null) {
            return "redirect:/login";
        }

        Course course = courseService.getCourseById(courseId);
        model.addAttribute("course", course);
        model.addAttribute("user", session.getAttribute("user"));

        return "course-details";
    }

}
