package com.assignment3.hertzreservation.repository;

import com.assignment3.hertzreservation.domain.person.Customer;

import java.util.HashMap;
import java.util.Map;

public class CustomerRepository {

    // In-memory storage: key = customer name, value = Customer object
    private static final Map<String, Customer> CUSTOMER_STORE = new HashMap<>();

    // Prevent instantiation
    private CustomerRepository() {}

    // Fetch existing customer by name (used for returning customers)
    public static Customer findByName(String name) {
        return CUSTOMER_STORE.get(name);
    }

    // Save or update customer
    public static void save(Customer customer) {
        CUSTOMER_STORE.put(customer.getName(), customer);
    }

    // Display all stored customers (debug / demo / understanding)
    public static void printAllCustomers() {

        if (CUSTOMER_STORE.isEmpty()) {
            System.out.println("\nNo customers stored yet.");
            return;
        }

        System.out.println("\n---- STORED CUSTOMERS ----");

        for (Customer customer : CUSTOMER_STORE.values()) {

            System.out.println(
                    "Name: " + customer.getName() +
                    " | Total Reservations: " +
                    customer.getReservationHistory().size()
            );
        }

        System.out.println("--------------------------");
    }
}
