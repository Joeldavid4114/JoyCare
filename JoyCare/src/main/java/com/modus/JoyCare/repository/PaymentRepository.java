package com.modus.JoyCare.repository;

import com.modus.JoyCare.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
//    Payment findByBookingId(Long bookingId);

    Payment findByRazorpayOrderId(String razorpayOrderId);
    Payment findByBookingId(Long bookingId);

}
