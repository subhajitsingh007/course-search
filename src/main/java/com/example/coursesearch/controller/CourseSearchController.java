package com.example.coursesearch.controller;

import com.example.coursesearch.model.CourseDocument;
import com.example.coursesearch.service.CourseSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseSearchController {

    @Autowired
    private CourseSearchService searchService;

    @GetMapping("/search")
    public List<CourseDocument> searchCourses(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String order
    ) {
        return searchService.searchCourses(keyword, category, type, minAge, maxAge, sortBy, order);
    }
}
