package com.modus.JoyCare.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="joy_payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;


    private double amount;

    private String status;

    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;

}
