package com.assignment3.hertzreservation.service;

import com.assignment3.hertzreservation.domain.enums.PersonType;
import com.assignment3.hertzreservation.domain.enums.VehicleSize;
import com.assignment3.hertzreservation.domain.enums.VehicleType;
import com.assignment3.hertzreservation.domain.person.Customer;
import com.assignment3.hertzreservation.domain.person.Person;
import com.assignment3.hertzreservation.domain.product.Product;
import com.assignment3.hertzreservation.util.DateUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductEligibilityService {

    public List<Product> getEligibleProducts(Person person,
                                             LocalDate startDate,
                                             LocalDate endDate,
                                             List<Product> inventory) {

        List<Product> eligible = new ArrayList<>();

        for (Product product : inventory) {

            // Date rule applies to everyone
            if (!DateUtil.isRangeWithinRange(
                    startDate,
                    endDate,
                    product.getValidFrom(),
                    product.getValidTo())) {
                continue;
            }

            // Customer-only rules
            if (person.getType() == PersonType.CUSTOMER) {

                Customer customer = (Customer) person;

                if (product.getVehicle().getSize() == VehicleSize.LARGE
                        && customer.getAnnualIncome() < 20000) {
                    continue;
                }

                if (product.getVehicle().getType() == VehicleType.SPORTS
                        && customer.getAge() < 25) {
                    continue;
                }
            }

            eligible.add(product);
        }

        return eligible;
    }
}
