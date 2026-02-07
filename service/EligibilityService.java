package com.assignment3.hertzreservation.service;

import com.assignment3.hertzreservation.domain.enums.DrivingViolationType;
import com.assignment3.hertzreservation.domain.enums.PersonType;
import com.assignment3.hertzreservation.domain.person.Customer;
import com.assignment3.hertzreservation.domain.person.Person;
import com.assignment3.hertzreservation.util.DateUtil;

public class EligibilityService {

    public boolean isEligible(Person person) {

        // Employees bypass customer eligibility rules
        if (person.getType() == PersonType.EMPLOYEE) {
            return true;
        }

        // Person is a CUSTOMER
        Customer customer = (Customer) person;

        // Rule 1: Age must be >= 18
        if (customer.getAge() < 18) {
            return false;
        }

        // Rule 2: Income OR Rental History
        boolean incomeEligible = customer.getAnnualIncome() > 10000;

        long rentalsLastYear = customer.getRentalHistory().stream()
                .filter(rental ->
                        DateUtil.isWithinLastOneYear(rental.getRentalDate()))
                .count();

        boolean rentalEligible = rentalsLastYear >= 3;

        if (!(incomeEligible || rentalEligible)) {
            return false;
        }

        // Rule 3: No accidents in last 1 year
        boolean hasRecentAccident = customer.getDrivingHistory().stream()
                .anyMatch(data ->
                        data.getViolationType() == DrivingViolationType.ACCIDENT &&
                        DateUtil.isWithinLastOneYear(data.getViolationDate())
                );

        return !hasRecentAccident;
    }
}
