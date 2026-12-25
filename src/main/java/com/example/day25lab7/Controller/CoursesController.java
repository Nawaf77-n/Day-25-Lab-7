package com.example.day25lab7.Controller;

import com.example.day25lab7.API.ApiResponse;
import com.example.day25lab7.Model.Courses;
import com.example.day25lab7.Service.CoursesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CoursesController {

    private final CoursesService coursesService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourses() {

        ArrayList<Courses> courses = coursesService.getCourses();

        if (courses.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("List is empty"));
        }

        return ResponseEntity.status(200).body(courses);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse (@RequestBody @Valid Courses course, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        coursesService.addCourse(course);

        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse (@RequestBody @Valid Courses courses, @PathVariable String id, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = coursesService.updateCourse(courses, id);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Course not founded"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse (@PathVariable String id) {
        boolean isDeleted = coursesService.deleteCourse(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Course not founded"));
    }

    @GetMapping("/get/course/{period}")
    public ResponseEntity<?> getCoursesByPeriod (@PathVariable String period) {

        if (!period.equalsIgnoreCase("short") && !period.equalsIgnoreCase("long")) {
            return ResponseEntity.status(400).body(new ApiResponse("Enter between long or short"));
        }

        return ResponseEntity.status(200).body(coursesService.getCoursesByPeriod(period));
    }
}
