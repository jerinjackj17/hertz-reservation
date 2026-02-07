package com.assignment3.hertzreservation.domain.history;

import java.time.LocalDate;

import com.assignment3.hertzreservation.domain.enums.DrivingViolationType;

public class DrivingData {

    private DrivingViolationType violationType;
    private LocalDate violationDate;

    public DrivingData(DrivingViolationType violationType, LocalDate violationDate) {
        this.violationType = violationType;
        this.violationDate = violationDate;
    }

    public DrivingViolationType getViolationType() {
        return violationType;
    }

    public LocalDate getViolationDate() {
        return violationDate;
    }
}
