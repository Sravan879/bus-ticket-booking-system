package com.mypaisaa.bus.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "booking_seats",
       uniqueConstraints = {
         @UniqueConstraint(name = "uq_seat_date", columnNames = {"travelDate", "seatCode"})
       },
       indexes = {
         @Index(name = "idx_seat_date", columnList = "travelDate")
       })
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class BookingSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String seatCode;

    @Column(nullable = false)
    private Integer seatIndex;

    @Column(nullable = false)
    private LocalDate travelDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;
}
