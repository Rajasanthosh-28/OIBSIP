package com.oibsip.library.controller;

import com.oibsip.library.model.Reservation;
import com.oibsip.library.service.ReservationService;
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
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/user/reservations")
    public ResponseEntity<Reservation> reserveBook(
            @RequestBody Map<String, Long> request) {

        Reservation reservation = reservationService.reserveBook(
                request.get("userId"),
                request.get("bookId")
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(reservation);
    }

    @GetMapping("/user/reservations/{userId}")
    public ResponseEntity<?> getUserReservations(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                reservationService.getUserReservations(userId));
    }

    @GetMapping("/admin/reservations")
    public ResponseEntity<?> getAllReservations() {

        return ResponseEntity.ok(
                reservationService.getAllReservations());
    }

    @PutMapping("/admin/reservations/{id}/status")
    public ResponseEntity<Reservation> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        return ResponseEntity.ok(
                reservationService.updateReservationStatus(
                        id,
                        request.get("status")
                )
        );
    }
}