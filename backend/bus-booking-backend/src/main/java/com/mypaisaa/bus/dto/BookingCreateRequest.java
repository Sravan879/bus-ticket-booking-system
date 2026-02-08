package com.mypaisaa.bus.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class BookingCreateRequest {

    @NotNull
    private LocalDate travelDate;

    @NotBlank
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @NotNull
    @Size(min = 1, max = 6, message = "You can select 1 to 6 seats")
    private List<@Pattern(regexp = "^A([1-9]|[1-5][0-9]|60)$", message = "Seat must be A1..A60") String> selectedSeats;
}
