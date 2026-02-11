package com.assignment3.hertzreservation.application;

import com.assignment3.hertzreservation.dao.ProductDtoService;
import com.assignment3.hertzreservation.dao.mongo.ProductMongoDtoServiceImpl;
import com.assignment3.hertzreservation.dao.mysql.ProductMySQLDtoServiceImpl;
import com.assignment3.hertzreservation.dao.mongo.ProductMongoDtoServiceImpl;
import com.assignment3.hertzreservation.domain.enums.EmployeeRoleType;
import com.assignment3.hertzreservation.domain.enums.PersonType;
import com.assignment3.hertzreservation.domain.enums.LoyaltyMembershipLevel;
import com.assignment3.hertzreservation.domain.history.*;
import com.assignment3.hertzreservation.domain.person.*;
import com.assignment3.hertzreservation.domain.product.Product;
import com.assignment3.hertzreservation.repository.CustomerRepository;
import com.assignment3.hertzreservation.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HertzReservationApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Keep the application running so in-memory data is preserved
        while (true) {

            System.out.println("\n==== HERTZ RESERVATION SYSTEM ====");
            System.out.println("1. New Reservation");
            System.out.println("2. View Stored Customers");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 3) {
                System.out.println("Exiting system...");
                break;
            }

            if (option == 2) {
                CustomerRepository.printAllCustomers();
                continue;
            }

            //user input for reservation

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            if (age < 18) {
                System.out.println("NOT eligible for reservation (Age < 18)");
                continue;
            }

            System.out.print("Person Type (CUSTOMER / EMPLOYEE): ");
            PersonType personType = PersonType.valueOf(scanner.nextLine().toUpperCase());

            Person person;

            //employee flow

            if (personType == PersonType.EMPLOYEE) {

                System.out.print("Years employed at Hertz: ");
                int yearsEmployed = scanner.nextInt();
                scanner.nextLine();

                person = new Employee(name, age, yearsEmployed);

            }
            //customer flow with eligibility checks and in-memory data reuse for returning customers
            else {

                // Check if customer already exists
                Customer existingCustomer = CustomerRepository.findByName(name);

                if (existingCustomer != null) {
                    // Returning customer — reuse stored data
                    person = existingCustomer;
                } else {

                    System.out.print("Annual Income: ");
                    double income = scanner.nextDouble();
                    scanner.nextLine();

                    List<RentalData> rentalHistory = new ArrayList<>();

                    // Low income customers must have rental history
                    if (income <= 10000) {

                        System.out.print("Number of rentals in last 1 year: ");
                        int rentalCount = scanner.nextInt();
                        scanner.nextLine();

                        if (rentalCount < 3) {
                            System.out.println("Customer NOT eligible");
                            continue;
                        }

                        for (int i = 0; i < rentalCount; i++) {
                            rentalHistory.add(
                                    new RentalData(LocalDate.now().minusMonths(3)));
                        }
                    }

                    System.out.print("Number of accidents in last 1 year: ");
                    int accidentCount = scanner.nextInt();
                    scanner.nextLine();

                    if (accidentCount > 0) {
                        System.out.println("Customer NOT eligible");
                        continue;
                    }

                    List<DrivingData> drivingHistory = new ArrayList<>();
                    List<ReservationHistory> reservationHistory = new ArrayList<>();

                    person = new Customer(
                            name,
                            age,
                            income,
                            rentalHistory,
                            drivingHistory,
                            reservationHistory);

                    CustomerRepository.save((Customer) person);
                }
            }

            //elegibility check thru service

            EligibilityService eligibilityService = new EligibilityService();
            if (!eligibilityService.isEligible(person)) {
                System.out.println("Person NOT eligible to make a reservation");
                continue;
            }

            System.out.print("Reservation Start Date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine());

            System.out.print("Reservation End Date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine());

            //filter products

            ProductDtoService productDtoService = new ProductMySQLDtoServiceImpl();
            //ProductDtoService productDtoService = new ProductMongoDtoServiceImpl();

            ProductEligibilityService productService =
                    new ProductEligibilityService(productDtoService);

            List<Product> eligibleProducts = productService.getEligibleProducts(
                    person,
                    startDate,
                    endDate);

            if (eligibleProducts.isEmpty()) {
                System.out.println("No vehicles available");
                continue;
            }

            EmployeeEligibilityService employeeService = new EmployeeEligibilityService();
            PricingService pricingService = new PricingService();
            CustomerLoyaltyService loyaltyService = new CustomerLoyaltyService();

            //display products

            System.out.println("\nEligible Products:");
            System.out.println("ID | CATEGORY | SIZE | TYPE | DRIVE | DURATION | FINAL PRICE");

            for (Product product : eligibleProducts) {

                BigDecimal displayPrice = product.getPrice();

                if (person.getType() == PersonType.EMPLOYEE) {

                    Employee employee = (Employee) person;

                    EmployeeRoleType role = employeeService.determineEmployeeRole(
                            employee.getYearsEmployed());

                    BigDecimal discount = employeeService.getDiscountPercentage(role);

                    displayPrice = pricingService.applyEmployeeDiscount(
                            product.getPrice(),
                            discount);
                }

                System.out.println(
                        product.getId() + " | " +
                                product.getVehicle().getCategory() + " | " +
                                product.getVehicle().getSize() + " | " +
                                product.getVehicle().getType() + " | " +
                                product.getVehicle().getDriveType() + " | " +
                                product.getDuration() + " | $" +
                                displayPrice);
            }

            //product selection

            System.out.print("\nSelect Product ID: ");
            int selectedId = scanner.nextInt();
            scanner.nextLine();

            Product selectedProduct = eligibleProducts.stream()
                    .filter(p -> p.getId() == selectedId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Invalid Product ID"));

            //price calculation based on number of days

            long numberOfDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;

            BigDecimal totalPrice = selectedProduct.getPrice()
                    .multiply(BigDecimal.valueOf(numberOfDays));

            //loyalty tier calculation

            if (person instanceof Customer customer) {

                customer.getReservationHistory().add(
                        new ReservationHistory(LocalDate.now(), totalPrice));

                // calculate total lifetime spend for display
                BigDecimal lifetimeTotal = BigDecimal.ZERO;
                for (ReservationHistory h : customer.getReservationHistory()) {
                    lifetimeTotal = lifetimeTotal.add(h.getTotalAmount());
                }

                LoyaltyMembershipLevel tier = loyaltyService.determineLoyaltyMembership(customer);

                System.out.println("\nTotal Days: " + numberOfDays);
                System.out.println("This Booking Amount: $" + totalPrice);

                // only show aggregation message if customer has past bookings
                if (customer.getReservationHistory().size() > 1) {
                    System.out.println("Total Spent So Far: $" + lifetimeTotal);
                }

                System.out.println("Customer Loyalty Tier: " + tier);

            }
        }

        scanner.close();
    }
}
