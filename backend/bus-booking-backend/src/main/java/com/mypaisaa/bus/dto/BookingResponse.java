package com.mypaisaa.bus.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class BookingResponse {
    private Long bookingId;
    private LocalDate travelDate;
    private String mobileNumber;
    private List<String> selectedSeats;
    private boolean boarded;
}
