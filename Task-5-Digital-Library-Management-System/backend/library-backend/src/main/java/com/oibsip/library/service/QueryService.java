package com.oibsip.library.service;

import com.oibsip.library.model.Query;
import com.oibsip.library.repository.QueryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QueryService {

    private final QueryRepository queryRepository;

    public QueryService(QueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    public Query submitQuery(Query query) {

        query.setStatus("PENDING");

        return queryRepository.save(query);
    }

    public List<Query> getAllQueries() {
        return queryRepository.findAllByOrderBySubmittedAtDesc();
    }

    public List<Query> getPendingQueries() {
        return queryRepository.findByStatus("PENDING");
    }

    public Query getQueryById(Long id) {

        return queryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Query not found"));
    }

    public Query updateQueryStatus(Long id, String status) {

        Query query = getQueryById(id);

        if (!List.of("PENDING", "IN_PROGRESS", "RESOLVED").contains(status)) {
            throw new RuntimeException("Invalid query status");
        }

        query.setStatus(status);

        return queryRepository.save(query);
    }

    public void deleteQuery(Long id) {

        Query query = getQueryById(id);

        queryRepository.delete(query);
    }
}