package com.assignment3.hertzreservation.domain.history;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ReservationHistory {

    private final LocalDate reservationDate;
    private final BigDecimal totalAmount;

    public ReservationHistory(LocalDate reservationDate, BigDecimal totalAmount) {
        this.reservationDate = reservationDate;
        this.totalAmount = totalAmount;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}
