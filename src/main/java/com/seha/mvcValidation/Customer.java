package com.seha.mvcValidation;

import com.seha.mvcValidation.validation.CourseCode;
import jakarta.validation.constraints.*;

public class Customer {

    private String firstName;

    @Size(min = 1,message = "is required")
    @NotNull(message = "is required")
    private String lastName;


    @NotNull(message = "is required")
    @Max(value = 10, message = "value must be equal or less to 10")
    @Min(value = 0, message = "value must be equal or greater to 0")
    private Integer freePasses;


    @Pattern(regexp = "^[a-zA-Z0-9]{5}", message = "only 5 chars and/or digits")
    private String postalCode;

    //@CourseCode/*(value = "JavaCourse-", message = "course name must start with JavaCourse-")*/
    @CourseCode(value = "JavaCourse-", message = "course name must start with JavaCourse-")
    private String courseName;


    public Customer() {
    }


    public Customer(String firstName, String lastName, Integer freePasses, String postalCode, String courseName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.freePasses = freePasses;
        this.postalCode = postalCode;
        this.courseName = courseName;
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


    public Integer getFreePasses() {
        return freePasses;
    }

    public void setFreePasses(Integer freePass) {
        this.freePasses = freePass;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", freePasses=" + freePasses +
                ", postalCode='" + postalCode + '\'' +
                ", courseName='" + courseName + '\'' +
                '}';
    }
}
