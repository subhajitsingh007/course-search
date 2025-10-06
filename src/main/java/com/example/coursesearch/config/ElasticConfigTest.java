package com.example.coursesearch.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.InfoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ElasticConfigTest implements CommandLineRunner {

    private final ElasticsearchClient elasticsearchClient;

    @Override
    public void run(String... args) throws Exception {
        InfoResponse info = elasticsearchClient.info();
        System.out.println("✅ Connected to Elasticsearch cluster: " + info.clusterName());
        System.out.println("📦 Elasticsearch version: " + info.version().number());
    }
}
