package com.mypaisaa.bus.repository;

import com.mypaisaa.bus.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByTravelDateOrderByBookingIdAsc(LocalDate travelDate);
}
