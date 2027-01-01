package com.oibsip.library.service;

import com.oibsip.library.model.Book;
import com.oibsip.library.model.Reservation;
import com.oibsip.library.model.User;
import com.oibsip.library.repository.BookRepository;
import com.oibsip.library.repository.ReservationRepository;
import com.oibsip.library.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            BookRepository bookRepository,
            UserRepository userRepository) {

        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Reservation reserveBook(Long userId, Long bookId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!user.isEnabled()) {
            throw new RuntimeException("User account is disabled");
        }

        if (book.getAvailableQuantity() > 0) {
            throw new RuntimeException("Book is currently available. You can issue it directly.");
        }

        List<Reservation> existingReservations =
                reservationRepository.findByUserAndStatus(user, "PENDING");

        boolean alreadyReserved = existingReservations.stream()
                .anyMatch(reservation ->
                        reservation.getBook().getId().equals(bookId));

        if (alreadyReserved) {
            throw new RuntimeException("You have already reserved this book");
        }

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setReservationDate(LocalDate.now());
        reservation.setExpiryDate(LocalDate.now().plusDays(7));
        reservation.setStatus("PENDING");

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getUserReservations(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return reservationRepository.findByUser(user);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Transactional
    public Reservation updateReservationStatus(Long reservationId, String status) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        if (!List.of("PENDING", "READY", "CANCELLED").contains(status)) {
            throw new RuntimeException("Invalid reservation status");
        }

        reservation.setStatus(status);

        return reservationRepository.save(reservation);
    }
}