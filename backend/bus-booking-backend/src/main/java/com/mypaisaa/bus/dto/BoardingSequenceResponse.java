package com.mypaisaa.bus.dto;

import lombok.*;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class BoardingSequenceResponse {

    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class SequenceItem {
        private int sequenceNumber;
        private Long bookingId;
        private List<String> seats;
        private String mobileNumber;
        private int blockingPosition;
        private boolean boarded;
    }

    private List<SequenceItem> optimalSequence;
    private int totalTimeSeconds;
}
