package com.modus.JoyCare.controller;

import com.modus.JoyCare.dtos.RazorpayResponse;
import com.modus.JoyCare.model.Payment;
import com.modus.JoyCare.repository.PaymentRepository;
import com.razorpay.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class VerifyPaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody RazorpayResponse response) {
        try {
            String payload = response.getRazorpayOrderId() + "|" + response.getRazorpayPaymentId();
            boolean isValid = Utils.verifySignature(payload, response.getRazorpaySignature(), "V12KGIYbTFXICWis2vMpNNSN");

            if (isValid) {
                Payment payment = paymentRepository.findByRazorpayOrderId(response.getRazorpayOrderId());
                if (payment != null) {
                    payment.setStatus("PAID");
                    payment.setRazorpayPaymentId(response.getRazorpayPaymentId());
                    payment.setRazorpaySignature(response.getRazorpaySignature());
                    paymentRepository.save(payment);
                    return ResponseEntity.ok("Payment verified and saved.");
                } else {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Payment record not found.");
                }
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid signature");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
}