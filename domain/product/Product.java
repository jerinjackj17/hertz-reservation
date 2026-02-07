package com.assignment3.hertzreservation.domain.product;

import com.assignment3.hertzreservation.domain.enums.DurationType;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Product {

    private int id;
    private Vehicle vehicle;
    private DurationType duration;
    private BigDecimal price;
    private LocalDate validFrom;
    private LocalDate validTo;

    public Product(int id,
                   Vehicle vehicle,
                   DurationType duration,
                   BigDecimal price,
                   LocalDate validFrom,
                   LocalDate validTo) {
        this.id = id;
        this.vehicle = vehicle;
        this.duration = duration;
        this.price = price;
        this.validFrom = validFrom;
        this.validTo = validTo;
    }

    public int getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public DurationType getDuration() {
        return duration;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }
}
