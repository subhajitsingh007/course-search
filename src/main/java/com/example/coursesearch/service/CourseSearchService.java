package com.example.coursesearch.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.SortOrder;
import co.elastic.clients.elasticsearch._types.query_dsl.BoolQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.MatchAllQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.MatchQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.MultiMatchQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.example.coursesearch.model.CourseDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseSearchService {

    private final ElasticsearchClient elasticsearchClient;

    public List<CourseDocument> searchCourses(
            String keyword,
            String category,
            String type,
            Integer minAge,
            Integer maxAge,
            String sortBy,
            String order
    ) {
        try {
            // 1) Build must queries (without age range to avoid RangeQuery builder incompatibilities)
            List<Query> mustQueries = new ArrayList<>();

            if (keyword != null && !keyword.isEmpty()) {
                mustQueries.add(Query.of(q -> q.multiMatch(
                        MultiMatchQuery.of(m -> m
                                .fields("title", "description")
                                .query(keyword)
                        )
                )));
            }

            if (category != null && !category.isEmpty()) {
                mustQueries.add(MatchQuery.of(m -> m.field("category").query(category))._toQuery());
            }

            if (type != null && !type.isEmpty()) {
                mustQueries.add(MatchQuery.of(m -> m.field("type").query(type))._toQuery());
            }

            Query finalQuery = mustQueries.isEmpty()
                    ? MatchAllQuery.of(m -> m)._toQuery()
                    : BoolQuery.of(b -> b.must(mustQueries))._toQuery();

            // 2) Build search request
            SearchRequest.Builder searchRequest = new SearchRequest.Builder()
                    .index("courses")
                    .query(finalQuery)
                    .size(200); // fetch more to allow post-filtering

            // 3) Sorting (kept server-side)
            if (sortBy != null && !sortBy.isEmpty()) {
                SortOrder sortOrder = "desc".equalsIgnoreCase(order) ? SortOrder.Desc : SortOrder.Asc;
                searchRequest.sort(s -> s.field(f -> f.field(sortBy).order(sortOrder)));
            }

            // 4) Execute
            SearchResponse<CourseDocument> response =
                    elasticsearchClient.search(searchRequest.build(), CourseDocument.class);

            // 5) Post-filter age in Java to bypass RangeQuery builder differences
            return response.hits().hits().stream()
                    .map(hit -> hit.source())
                    .filter(doc -> {
                        if (doc == null) return false;
                        boolean ok = true;
                        if (minAge != null) ok &= (doc.getMinAge() != null && doc.getMinAge() >= minAge);
                        if (maxAge != null) ok &= (doc.getMinAge() != null && doc.getMinAge() <= maxAge);
                        return ok;
                    })
                    .toList();

        } catch (IOException e) {
            throw new RuntimeException("Error while searching courses", e);
        }
    }
}
