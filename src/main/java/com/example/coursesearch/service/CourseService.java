package com.example.coursesearch.service;

import com.example.coursesearch.model.CourseDocument;
import com.example.coursesearch.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;

    public List<CourseDocument> searchByKeyword(String keyword) {
        return courseRepository.findByTitleContainingIgnoreCase(keyword);
    }

    public Iterable<CourseDocument> getAllCourses() {
        return courseRepository.findAll();
    }
}
