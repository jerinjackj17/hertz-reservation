package com.assignment3.hertzreservation.service;

import com.assignment3.hertzreservation.dao.ProductDtoService;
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

    // DAO reference to fetch products from DB
    private ProductDtoService productDtoService;

    // constructor injection
    public ProductEligibilityService(ProductDtoService productDtoService) {
        this.productDtoService = productDtoService;
    }

    public List<Product> getEligibleProducts(Person person,
                                             LocalDate startDate,
                                             LocalDate endDate) {

        // fetch all products from DB
        List<Product> inventory = productDtoService.findProducts();

        List<Product> eligible = new ArrayList<>();

        for (Product product : inventory) {

            // date validity check applies to everyone
            if (!DateUtil.isRangeWithinRange(
                    startDate,
                    endDate,
                    product.getValidFrom(),
                    product.getValidTo())) {
                continue;
            }

            // customer-specific rules
            if (person.getType() == PersonType.CUSTOMER) {

                Customer customer = (Customer) person;

                // large vehicles need higher income
                if (product.getVehicle().getSize() == VehicleSize.LARGE
                        && customer.getAnnualIncome() < 20000) {
                    continue;
                }

                // sports vehicles need higher age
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
