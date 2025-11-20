package com.modus.JoyCare.dtos;

import lombok.Data;

@Data
public class PaymentRequest {

    private double amount;
    private Long bookingId;

}
