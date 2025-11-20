package com.modus.JoyCare.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportDTO {

    private Long bookingId;
    private String serviceName;
    private LocalDateTime dateTime;
    private String status;
    private Double amount;
    private String paymentId; // this will store razorpayPaymentId
}
