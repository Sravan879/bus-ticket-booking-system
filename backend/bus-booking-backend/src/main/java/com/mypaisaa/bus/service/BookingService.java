package com.mypaisaa.bus.service;

import com.mypaisaa.bus.dto.*;
import com.mypaisaa.bus.entity.Booking;
import com.mypaisaa.bus.entity.BookingSeat;
import com.mypaisaa.bus.repository.BookingRepository;
import com.mypaisaa.bus.repository.BookingSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final SeatService seatService;

    @Transactional
    public BookingResponse createBooking(BookingCreateRequest req) {
        validateTravelDate(req.getTravelDate());
        validateMax6SeatsPerMobile(req.getTravelDate(), req.getMobileNumber(), req.getSelectedSeats().size());

        List<String> uniqueSeats = normalizeSeats(req.getSelectedSeats());
        validateSeatsAvailability(req.getTravelDate(), uniqueSeats);

        Booking booking = Booking.builder()
                .travelDate(req.getTravelDate())
                .mobileNumber(req.getMobileNumber())
                .boarded(false)
                .build();

        List<BookingSeat> seats = uniqueSeats.stream().map(code -> {
            int idx = seatService.seatIndexFromCode(code);
            seatService.validateSeatRange(idx);
            return BookingSeat.builder()
                    .seatCode(code)
                    .seatIndex(idx)
                    .travelDate(req.getTravelDate())
                    .booking(booking)
                    .build();
        }).toList();

        booking.getSeats().addAll(seats);

        Booking saved = bookingRepository.save(booking);

        return toResponse(saved);
    }

    @Transactional
    public BookingResponse updateBooking(Long bookingId, BookingUpdateRequest req) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Booking ID not found"));

        validateTravelDate(booking.getTravelDate());

        List<String> uniqueSeats = normalizeSeats(req.getSelectedSeats());

        // Enforce total seats per mobile per date <= 6 (including other bookings)
        long otherSeatsCount = 0;
        // Count seats from other bookings of same mobile/date by reading bookings for date
        for (Booking b : bookingRepository.findByTravelDateOrderByBookingIdAsc(booking.getTravelDate())) {
            if (b.getMobileNumber().equals(booking.getMobileNumber()) && !b.getBookingId().equals(bookingId)) {
                otherSeatsCount += b.getSeats().size();
            }
        }

        if (otherSeatsCount + uniqueSeats.size() > 6) {
            throw new IllegalArgumentException("Maximum 6 seats can be booked per mobile number per day");
        }

        // availability check excluding current booking seats
        Set<String> currentSeats = booking.getSeats().stream()
                .map(BookingSeat::getSeatCode)
                .collect(Collectors.toSet());

        for (String seat : uniqueSeats) {
            if (!currentSeats.contains(seat) && bookingSeatRepository.existsByTravelDateAndSeatCode(booking.getTravelDate(), seat)) {
                throw new IllegalArgumentException("Seat " + seat + " is already booked for the selected date");
            }
        }

        booking.getSeats().clear();

        List<BookingSeat> seats = uniqueSeats.stream().map(code -> {
            int idx = seatService.seatIndexFromCode(code);
            seatService.validateSeatRange(idx);
            return BookingSeat.builder()
                    .seatCode(code)
                    .seatIndex(idx)
                    .travelDate(booking.getTravelDate())
                    .booking(booking)
                    .build();
        }).toList();

        booking.getSeats().addAll(seats);

        Booking saved = bookingRepository.save(booking);
        return toResponse(saved);
    }

    @Transactional
    public void markBoarded(Long bookingId, boolean boarded) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Booking ID not found"));
        booking.setBoarded(boarded);
        bookingRepository.save(booking);
    }

    @Transactional(readOnly = true)
    public List<BookingListItemResponse> listBookings(LocalDate date) {
        List<Booking> bookings = bookingRepository.findByTravelDateOrderByBookingIdAsc(date);
        List<BookingListItemResponse> result = new ArrayList<>();
        int seq = 1;
        for (Booking b : bookings) {
            result.add(BookingListItemResponse.builder()
                    .sequenceNumber(seq++)
                    .bookingId(b.getBookingId())
                    .seats(b.getSeats().stream().map(BookingSeat::getSeatCode).sorted().toList())
                    .mobileNumber(b.getMobileNumber())
                    .boarded(b.isBoarded())
                    .build());
        }
        return result;
    }

    private void validateTravelDate(LocalDate travelDate) {
        if (travelDate == null) throw new IllegalArgumentException("Travel Date is required");
        if (travelDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Travel Date cannot be in the past");
        }
    }

    private void validateMax6SeatsPerMobile(LocalDate date, String mobile, int newSeatsCount) {
        long alreadyBooked = bookingSeatRepository.countByTravelDateAndBooking_MobileNumber(date, mobile);
        if (alreadyBooked + newSeatsCount > 6) {
            throw new IllegalArgumentException("Maximum 6 seats can be booked per mobile number per day");
        }
    }

    private List<String> normalizeSeats(List<String> seats) {
        if (seats == null || seats.isEmpty()) throw new IllegalArgumentException("At least one seat must be selected");
        return seats.stream()
                .map(String::trim)
                .map(String::toUpperCase)
                .distinct()
                .toList();
    }

    private void validateSeatsAvailability(LocalDate date, List<String> seats) {
        for (String seat : seats) {
            if (bookingSeatRepository.existsByTravelDateAndSeatCode(date, seat)) {
                throw new IllegalArgumentException("Seat " + seat + " is already booked for the selected date");
            }
        }
    }

    private BookingResponse toResponse(Booking booking) {
        return BookingResponse.builder()
                .bookingId(booking.getBookingId())
                .travelDate(booking.getTravelDate())
                .mobileNumber(booking.getMobileNumber())
                .selectedSeats(booking.getSeats().stream().map(BookingSeat::getSeatCode).sorted().toList())
                .boarded(booking.isBoarded())
                .build();
    }
}
