package com.assignment3.hertzreservation.service;
import com.assignment3.hertzreservation.domain.enums.EmployeeRoleType;
import java.math.BigDecimal;

public class EmployeeEligibilityService {

    public EmployeeRoleType determineEmployeeRole(int yearsEmployed) {

        if (yearsEmployed > 10) {
            return EmployeeRoleType.SR_MANAGER;
        } else if (yearsEmployed > 5) {
            return EmployeeRoleType.MANAGER;
        } else if (yearsEmployed >= 1) {
            return EmployeeRoleType.SR_STAFF;
        } else {
            return EmployeeRoleType.STAFF_MEMBER;
        }
    }

    public BigDecimal getDiscountPercentage(EmployeeRoleType roleType) {

        switch (roleType) {
            case SR_MANAGER:
                return new BigDecimal("0.50");
            case MANAGER:
                return new BigDecimal("0.30");
            case SR_STAFF:
                return new BigDecimal("0.10");
            case STAFF_MEMBER:
                return new BigDecimal("0.05");
            default:
                return BigDecimal.ZERO;
        }
    }
}

