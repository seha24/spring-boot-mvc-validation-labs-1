package com.seha.mvcValidation.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = CourseCodeConstraintValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CourseCode {

    //define default value
    String value() default "onlineCourse-";

    //define default message
    String message() default "must start with onlineCourse-";


    //define default groups     (group validation constraints)
    Class<?>[] groups() default {};


    //define default payloads   (additional information about the validation error)
    Class<? extends Payload>[] payload() default {};

}
