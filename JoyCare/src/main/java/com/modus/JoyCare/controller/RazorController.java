package com.modus.JoyCare.controller;

import com.modus.JoyCare.model.Booking;
import com.modus.JoyCare.model.Payment;
import com.modus.JoyCare.repository.BookingRepository;
import com.modus.JoyCare.repository.PaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class RazorController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @PostMapping("/createOrder/{bookingId}")
    public ResponseEntity<?> createOrder(@PathVariable Long bookingId) {
        try {
            Booking booking = bookingRepository.findById(bookingId).orElse(null);
            if (booking == null) {
                return ResponseEntity.badRequest().body("Booking not found");
            }

            // ⭐ Check if payment already exists
            Payment existingPayment = paymentRepository.findByBookingId(bookingId);
            if (existingPayment != null) {
                // If order already exists, return the same order details
                JSONObject response = new JSONObject();
                response.put("orderId", existingPayment.getRazorpayOrderId());
                response.put("amount", (int) (existingPayment.getAmount() * 100));
                response.put("currency", "INR");

                return ResponseEntity.ok(response.toMap());
            }

            RazorpayClient razorpay = new RazorpayClient(
                    "rzp_test_RcpF9x2MP2aDFh",
                    "V12KGIYbTFXICWis2vMpNNSN"
            );

            double amount = booking.getService().getPrice() * 100;

            JSONObject options = new JSONObject();
            options.put("amount", (int) amount);
            options.put("currency", "INR");
            options.put("receipt", "rcpt_" + bookingId);

            Order order = razorpay.orders.create(options);

            // Save NEW payment entry only if it does not exist
            Payment payment = new Payment();
            payment.setBooking(booking);
            payment.setAmount(booking.getService().getPrice());
            payment.setStatus("CREATED");
            payment.setRazorpayOrderId(order.get("id"));
            paymentRepository.save(payment);

            JSONObject response = new JSONObject();
            response.put("orderId", order.get("id").toString());
            response.put("amount", order.get("amount").toString());
            response.put("currency", order.get("currency").toString());

            return ResponseEntity.ok(response.toMap());

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Error in createOrder: " + e.getMessage());
        }
    }

}
