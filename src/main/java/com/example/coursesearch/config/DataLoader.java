package com.example.coursesearch.config;

import com.example.coursesearch.model.CourseDocument;
import com.example.coursesearch.repository.CourseRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader {

    private final CourseRepository courseRepository;
    private final ObjectMapper objectMapper;

    @PostConstruct
    public void loadData() throws Exception {
        if (courseRepository.count() == 0) {
            InputStream inputStream = getClass().getResourceAsStream("/sample-courses.json");

            // ✅ Register support for Java 8 date/time types
            objectMapper.registerModule(new JavaTimeModule());

            List<CourseDocument> courses = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<CourseDocument>>() {}
            );

            courseRepository.saveAll(courses);
            System.out.println("✅ Sample courses indexed successfully!");
        }
    }
}
