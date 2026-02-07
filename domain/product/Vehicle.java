package com.assignment3.hertzreservation.domain.product;

import com.assignment3.hertzreservation.domain.enums.*;

public class Vehicle {

    private VehicleCategory category;
    private VehicleSize size;
    private VehicleType type;
    private DriveType driveType;

    public Vehicle(VehicleCategory category,
                   VehicleSize size,
                   VehicleType type,
                   DriveType driveType) {
        this.category = category;
        this.size = size;
        this.type = type;
        this.driveType = driveType;
    }

    public VehicleCategory getCategory() {
        return category;
    }

    public VehicleSize getSize() {
        return size;
    }

    public VehicleType getType() {
        return type;
    }

    public DriveType getDriveType() {
        return driveType;
    }
}
