package com.oibsip.library.repository;

import com.oibsip.library.model.Reservation;
import com.oibsip.library.model.User;
import com.oibsip.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUser(User user);

    List<Reservation> findByBook(Book book);

    List<Reservation> findByStatus(String status);

    List<Reservation> findByUserAndStatus(User user, String status);

    List<Reservation> findByBookAndStatus(Book book, String status);
}