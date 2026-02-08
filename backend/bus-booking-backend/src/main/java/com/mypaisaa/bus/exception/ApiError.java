package com.mypaisaa.bus.exception;

import lombok.*;

import java.time.Instant;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ApiError {
    private Instant timestamp;
    private int status;
    private String message;
}
