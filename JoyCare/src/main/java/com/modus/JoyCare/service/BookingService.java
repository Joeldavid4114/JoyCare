package com.modus.JoyCare.service;

import com.modus.JoyCare.model.Booking;
import com.modus.JoyCare.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private NotificationService notificationService;

    // 1. CREATE BOOKING + SEND EMAIL
    public Booking save(Booking booking) {

        Booking savedBooking = bookingRepository.save(booking);

        // Send booking confirmation email
        try {
            notificationService.sendEmail(
                    savedBooking.getUser().getEmail(),
                    "Booking Confirmed – JoyCare",
                    "Dear " + savedBooking.getUser().getName() + ",\n\n"
                            + "Your booking for the service: " + savedBooking.getService().getName()
                            + " has been successfully confirmed.\n"
                            + "Scheduled Date & Time: " + savedBooking.getDateTime() + "\n\n"
                            + "Thank you for choosing JoyCare! 💙"
            );
        } catch (Exception e) {
            System.out.println("Failed to send booking confirmation email.");
        }

        return savedBooking;
    }

    // 2. GET ALL BOOKINGS
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // 3. GET BOOKINGS BY USER
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // 4. DELETE BOOKING
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    // 5. GET BOOKING BY ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

}
