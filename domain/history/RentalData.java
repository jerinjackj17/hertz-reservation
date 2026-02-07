package com.assignment3.hertzreservation.domain.history;

import java.time.LocalDate;

public class RentalData {
    private LocalDate rentalDate;

    public RentalData(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }               
    public LocalDate getRentalDate() {
        return rentalDate;
    }
}
