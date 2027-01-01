package com.oibsip.library.controller;

import com.oibsip.library.model.Query;
import com.oibsip.library.service.QueryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "http://localhost:5173"
})
public class QueryController {

    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }

    @PostMapping("/contact")
    public ResponseEntity<Query> submitQuery(@RequestBody Query query) {

        Query savedQuery = queryService.submitQuery(query);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedQuery);
    }

    @GetMapping("/admin/queries")
    public ResponseEntity<?> getAllQueries() {
        return ResponseEntity.ok(queryService.getAllQueries());
    }

    @GetMapping("/admin/queries/pending")
    public ResponseEntity<?> getPendingQueries() {
        return ResponseEntity.ok(queryService.getPendingQueries());
    }

    @PutMapping("/admin/queries/{id}/status")
    public ResponseEntity<?> updateQueryStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        return ResponseEntity.ok(
                queryService.updateQueryStatus(
                        id,
                        request.get("status")
                )
        );
    }

    @DeleteMapping("/admin/queries/{id}")
    public ResponseEntity<String> deleteQuery(@PathVariable Long id) {

        queryService.deleteQuery(id);

        return ResponseEntity.ok("Query deleted successfully");
    }
}