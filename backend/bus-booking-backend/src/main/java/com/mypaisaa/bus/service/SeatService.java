package com.mypaisaa.bus.service;

import org.springframework.stereotype.Service;

@Service
public class SeatService {

    public int seatIndexFromCode(String seatCode) {
        return Integer.parseInt(seatCode.substring(1));
    }

    public void validateSeatRange(int seatIndex) {
        if (seatIndex < 1 || seatIndex > 60) {
            throw new IllegalArgumentException("Seat must be between A1 and A60");
        }
    }
}
