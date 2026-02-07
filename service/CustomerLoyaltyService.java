package com.assignment3.hertzreservation.service;

import com.assignment3.hertzreservation.domain.enums.LoyaltyMembershipLevel;
import com.assignment3.hertzreservation.domain.history.ReservationHistory;
import com.assignment3.hertzreservation.domain.person.Customer;

import java.math.BigDecimal;

public class CustomerLoyaltyService {

    public LoyaltyMembershipLevel determineLoyaltyMembership(Customer customer) {

        BigDecimal totalSpent = BigDecimal.ZERO;

        for (ReservationHistory history : customer.getReservationHistory()) {
            totalSpent = totalSpent.add(history.getTotalAmount());
        }

        if (totalSpent.compareTo(new BigDecimal("1500")) > 0) {
            return LoyaltyMembershipLevel.DIAMOND;
        } else if (totalSpent.compareTo(new BigDecimal("1000")) > 0) {
            return LoyaltyMembershipLevel.GOLD;
        } else if (totalSpent.compareTo(new BigDecimal("500")) > 0) {
            return LoyaltyMembershipLevel.SILVER;
        } else {
            return LoyaltyMembershipLevel.MEMBER;
        }
    }
}
