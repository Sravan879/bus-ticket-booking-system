package com.mypaisaa.bus.controller;

import com.mypaisaa.bus.dto.*;
import com.mypaisaa.bus.service.BookingService;
import com.mypaisaa.bus.service.BoardingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final BoardingService boardingService;

    @PostMapping("/bookings")
    public BookingResponse create(@Valid @RequestBody BookingCreateRequest request) {
        return bookingService.createBooking(request);
    }

    @PutMapping("/bookings/{bookingId}")
    public BookingResponse update(@PathVariable Long bookingId,
                                  @Valid @RequestBody BookingUpdateRequest request) {
        return bookingService.updateBooking(bookingId, request);
    }

    @GetMapping("/bookings")
    public List<BookingListItemResponse> list(@RequestParam("date") LocalDate date) {
        return bookingService.listBookings(date);
    }

    @PostMapping("/bookings/{bookingId}/board")
    public void markBoarded(@PathVariable Long bookingId, @RequestParam("value") boolean value) {
        bookingService.markBoarded(bookingId, value);
    }

    @GetMapping("/boarding-sequence")
    public BoardingSequenceResponse boardingSequence(@RequestParam("date") LocalDate date) {
        return boardingService.computeOptimalSequence(date);
    }
}
