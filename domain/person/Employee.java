package com.assignment3.hertzreservation.domain.person;
import com.assignment3.hertzreservation.domain.enums.EmployeeRoleType;
import com.assignment3.hertzreservation.domain.enums.PersonType;  

public class Employee extends Person {

    private int yearsEmployed;
    private EmployeeRoleType roleType;
// Constructor
    public Employee(String name, int age, int yearsEmployed) {
        // Calling parent class constructor
        super(name, age, PersonType.EMPLOYEE);
        this.yearsEmployed = yearsEmployed;
    }

    public int getYearsEmployed() {
        return yearsEmployed;
    }

    public EmployeeRoleType getRoleType() {
        return roleType;
    }

    public void setRoleType(EmployeeRoleType roleType) {
        this.roleType = roleType;
    }
}

