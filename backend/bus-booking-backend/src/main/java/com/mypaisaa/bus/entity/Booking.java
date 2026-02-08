package com.mypaisaa.bus.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bookings",
       indexes = {
         @Index(name = "idx_booking_date", columnList = "travelDate"),
         @Index(name = "idx_booking_date_mobile", columnList = "travelDate,mobileNumber")
       })
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @Column(nullable = false)
    private LocalDate travelDate;

    @Column(nullable = false, length = 10)
    private String mobileNumber;

    @Column(nullable = false)
    private boolean boarded;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    private List<BookingSeat> seats = new ArrayList<>();
}
