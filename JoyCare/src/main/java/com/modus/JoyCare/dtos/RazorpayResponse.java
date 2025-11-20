package com.modus.JoyCare.dtos;

import lombok.Data;

@Data
public class RazorpayResponse {

    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;

}
