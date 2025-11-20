package com.modus.JoyCare.service;

import com.modus.JoyCare.model.Booking;
import com.modus.JoyCare.model.Payment;
import com.modus.JoyCare.repository.PaymentRepository;
import com.modus.JoyCare.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private NotificationService notificationService;

    public Payment savePayment(Payment payment) {

        // 1️⃣ Save payment first
        Payment savedPayment = paymentRepository.save(payment);

        // 2️⃣ Fetch booking for email details
        Booking booking = bookingRepository.findById(payment.getBooking().getId())
                .orElse(null);

        if (booking != null) {
            try {
                // 3️⃣ Send Email Notification
                notificationService.sendEmail(
                        booking.getUser().getEmail(),
                        "Payment Successful – JoyCare",
                        "Hello " + booking.getUser().getName() + ",\n\n" +
                                "Your payment of ₹" + booking.getService().getPrice() + " has been successfully received.\n\n" +
                                "Service: " + booking.getService().getName() + "\n" +
                                "Booking ID: " + booking.getId() + "\n" +
                                "Payment ID: " + savedPayment.getRazorpayPaymentId() + "\n\n" +
                                "Thank you for choosing JoyCare 💙\n" +
                                "We are always here to support you."
                );

            } catch (Exception e) {
                System.out.println("❌ Failed to send payment success email " + e.getMessage());
            }
        }

        return savedPayment;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentByBookingId(Long bookingId) {
        return paymentRepository.findByBookingId(bookingId);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}
