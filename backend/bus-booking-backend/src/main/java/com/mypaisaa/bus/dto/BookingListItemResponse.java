package com.mypaisaa.bus.dto;

import lombok.*;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class BookingListItemResponse {
    private int sequenceNumber;
    private Long bookingId;
    private List<String> seats;
    private String mobileNumber;
    private boolean boarded;
}
