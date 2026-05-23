package org.example;

public class Hero {

    private String firstName;
    private String lastName;

    public Hero(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
