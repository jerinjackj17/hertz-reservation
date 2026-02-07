package com.assignment3.hertzreservation.domain.person;

import com.assignment3.hertzreservation.domain.enums.PersonType;

public abstract class Person {

    private String name;
    private int age;
    private PersonType type;

    protected Person(String name, int age, PersonType type) {
        this.name = name;
        this.age = age;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public PersonType getType() {
        return type;
    }
}
