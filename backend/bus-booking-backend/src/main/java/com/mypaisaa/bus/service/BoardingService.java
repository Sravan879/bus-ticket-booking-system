package com.mypaisaa.bus.service;

import com.mypaisaa.bus.dto.BoardingSequenceResponse;
import com.mypaisaa.bus.entity.Booking;
import com.mypaisaa.bus.entity.BookingSeat;
import com.mypaisaa.bus.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BoardingService {

    private final BookingRepository bookingRepository;

    public BoardingSequenceResponse computeOptimalSequence(LocalDate date) {
        List<Booking> bookings = bookingRepository.findByTravelDateOrderByBookingIdAsc(date);

        List<BoardingSequenceResponse.SequenceItem> items = bookings.stream().map(b -> {
            int blockingPos = b.getSeats().stream()
                    .mapToInt(BookingSeat::getSeatIndex)
                    .min()
                    .orElse(1);

            List<String> seats = b.getSeats().stream()
                    .map(BookingSeat::getSeatCode)
                    .sorted()
                    .toList();

            return BoardingSequenceResponse.SequenceItem.builder()
                    .bookingId(b.getBookingId())
                    .seats(seats)
                    .mobileNumber(b.getMobileNumber())
                    .blockingPosition(blockingPos)
                    .boarded(b.isBoarded())
                    .build();
        }).collect(Collectors.toList());

        items.sort(Comparator
                .comparingInt(BoardingSequenceResponse.SequenceItem::getBlockingPosition).reversed()
                .thenComparingLong(BoardingSequenceResponse.SequenceItem::getBookingId));

        for (int i = 0; i < items.size(); i++) {
            items.get(i).setSequenceNumber(i + 1);
        }

        int totalTime = computeTotalTimeSeconds(items);

        return BoardingSequenceResponse.builder()
                .optimalSequence(items)
                .totalTimeSeconds(totalTime)
                .build();
    }

    private int computeTotalTimeSeconds(List<BoardingSequenceResponse.SequenceItem> ordered) {
        if (ordered.isEmpty()) return 0;

        int settle = 60;
        Map<Long, Integer> end = new HashMap<>();

        for (int j = 0; j < ordered.size(); j++) {
            var cur = ordered.get(j);
            int curStart = 0;

            for (int i = 0; i < j; i++) {
                var prev = ordered.get(i);
                if (prev.getBlockingPosition() < cur.getBlockingPosition()) {
                    curStart = Math.max(curStart, end.get(prev.getBookingId()));
                }
            }

            end.put(cur.getBookingId(), curStart + settle);
        }

        return end.values().stream().mapToInt(x -> x).max().orElse(0);
    }
}
