package com.mypaisaa.bus.repository;

import com.mypaisaa.bus.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {
    boolean existsByTravelDateAndSeatCode(LocalDate travelDate, String seatCode);
    long countByTravelDateAndBooking_MobileNumber(LocalDate travelDate, String mobileNumber);
}
