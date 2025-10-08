package com.example.coursesearch.repository;

import com.example.coursesearch.model.CourseDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import java.util.List;

public interface CourseRepository extends ElasticsearchRepository<CourseDocument, String> {
    List<CourseDocument> findByTitleContainingIgnoreCase(String title);
}
