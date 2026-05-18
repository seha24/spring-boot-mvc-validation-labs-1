package com.seha.mvcValidation;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Customer {

    private String firstName;

    @Size(min = 1,message = "is required")
    @NotNull(message = "is required")
    private String lastName;

    @Max(value = 10, message = "value must be equal or less to 10")
    @Min(value = 0, message = "value must be equal or greater to 0")
    private int freePasses;


    public Customer() {
    }

    public Customer(String firstName, String lastName, int freePass) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.freePasses = freePass;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }


    public int getFreePasses() {
        return freePasses;
    }

    public void setFreePasses(int freePass) {
        this.freePasses = freePass;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", freePass=" + freePasses +
                '}';
    }
}
