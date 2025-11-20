package com.modus.JoyCare;

import com.modus.JoyCare.model.Booking;
import com.modus.JoyCare.repository.BookingRepository;
import com.modus.JoyCare.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ReminderScheduler {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private NotificationService notificationService;

    // Runs every 1 minute
    @Scheduled(fixedRate = 60000)
    public void sendReminders() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime reminderTime = now.plusMinutes(30);

        // fetch all bookings exactly 30 mins before their time
        List<Booking> bookings = bookingRepository.findByDateTime(reminderTime);

        for (Booking b : bookings) {
            notificationService.sendEmail(
                    b.getUser().getEmail(),
                    "Upcoming Hospital Visit",
                    "Hello " + b.getUser().getName() + ",\n\n"
                            + "This is a reminder for your hospital visit service scheduled at:\n"
                            + b.getDateTime() + "\n\n"
                            + "Thank you for using JoyCare 💙"
            );
        }
    }
}

