package com.modus.JoyCare.service;

import com.modus.JoyCare.dtos.ReportDTO;
import com.modus.JoyCare.model.Booking;
import com.modus.JoyCare.repository.ReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    @Autowired
    private ReportRepository reportRepository;

    public List<ReportDTO> getReportsByUser(Long userId) {

        List<Booking> bookings = reportRepository.getReportsByUser(userId);

        return bookings.stream().map(b -> {

            Double amount = 0.0;
            String paymentId = "N/A";

            if (b.getPayment() != null) {
                amount = b.getPayment().getAmount();
                paymentId = b.getPayment().getRazorpayPaymentId();
            }

            return new ReportDTO(
                    b.getId(),
                    b.getService().getName(),
                    b.getDateTime(),
                    b.getStatus(),
                    amount,
                    paymentId
            );
        }).toList();
    }
}
