package com.example.coursesearch.controller;

import com.example.coursesearch.model.CourseDocument;
import com.example.coursesearch.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    /*@GetMapping("/search")
    public List<CourseDocument> searchCourses(@RequestParam String keyword) {
        return courseService.searchByKeyword(keyword);
    }*/

    @GetMapping
    public Iterable<CourseDocument> getAllCourses() {
        return courseService.getAllCourses();
    }
}
