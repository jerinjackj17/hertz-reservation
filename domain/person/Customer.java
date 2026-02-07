package com.assignment3.hertzreservation.domain.person;

import com.assignment3.hertzreservation.domain.enums.PersonType;
import com.assignment3.hertzreservation.domain.history.DrivingData;
import com.assignment3.hertzreservation.domain.history.RentalData;
import com.assignment3.hertzreservation.domain.history.ReservationHistory;

import java.util.List;

public class Customer extends Person {

    private double annualIncome;
    private List<RentalData> rentalHistory;
    private List<DrivingData> drivingHistory;
    private List<ReservationHistory> reservationHistory;

    public Customer(String name,
                    int age,
                    double annualIncome,
                    List<RentalData> rentalHistory,
                    List<DrivingData> drivingHistory,
                    List<ReservationHistory> reservationHistory) {

        super(name, age, PersonType.CUSTOMER);
        this.annualIncome = annualIncome;
        this.rentalHistory = rentalHistory;
        this.drivingHistory = drivingHistory;
        this.reservationHistory = reservationHistory;
    }

    public double getAnnualIncome() {
        return annualIncome;
    }

    public List<RentalData> getRentalHistory() {
        return rentalHistory;
    }

    public List<DrivingData> getDrivingHistory() {
        return drivingHistory;
    }

    public List<ReservationHistory> getReservationHistory() {
        return reservationHistory;
    }
}
