package com.oibsip.library.controller;

import com.oibsip.library.model.Fine;
import com.oibsip.library.service.FineService;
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
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @GetMapping("/admin/fines")
    public ResponseEntity<?> getAllFines() {
        return ResponseEntity.ok(fineService.getAllFines());
    }

    @GetMapping("/admin/fines/unpaid")
    public ResponseEntity<?> getUnpaidFines() {
        return ResponseEntity.ok(fineService.getUnpaidFines());
    }

    @GetMapping("/user/fines/{userId}")
    public ResponseEntity<?> getUserFines(@PathVariable Long userId) {
        return ResponseEntity.ok(fineService.getUserFines(userId));
    }

    @GetMapping("/user/fines/{userId}/unpaid")
    public ResponseEntity<?> getUserUnpaidFines(@PathVariable Long userId) {
        return ResponseEntity.ok(fineService.getUserUnpaidFines(userId));
    }

    @PutMapping("/admin/fines/{fineId}/pay")
    public ResponseEntity<Fine> markFineAsPaid(
            @PathVariable Long fineId) {

        return ResponseEntity.ok(
                fineService.markFineAsPaid(fineId));
    }
}