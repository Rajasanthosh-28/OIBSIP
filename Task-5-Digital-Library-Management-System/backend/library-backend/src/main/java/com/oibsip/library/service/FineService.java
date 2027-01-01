package com.oibsip.library.service;

import com.oibsip.library.model.Fine;
import com.oibsip.library.model.User;
import com.oibsip.library.repository.FineRepository;
import com.oibsip.library.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class FineService {

    private final FineRepository fineRepository;
    private final UserRepository userRepository;

    public FineService(
            FineRepository fineRepository,
            UserRepository userRepository) {
        this.fineRepository = fineRepository;
        this.userRepository = userRepository;
    }

    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    public List<Fine> getUnpaidFines() {
        return fineRepository.findByPaid(false);
    }

    public List<Fine> getUserFines(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return fineRepository.findByBookIssueUser(user);
    }

    public List<Fine> getUserUnpaidFines(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return fineRepository.findByBookIssueUserAndPaid(user, false);
    }

    @Transactional
    public Fine markFineAsPaid(Long fineId) {

        Fine fine = fineRepository.findById(fineId)
                .orElseThrow(() -> new RuntimeException("Fine not found"));

        if (fine.isPaid()) {
            throw new RuntimeException("Fine is already paid");
        }

        fine.setPaid(true);
        fine.setPaidDate(LocalDate.now());

        return fineRepository.save(fine);
    }
}