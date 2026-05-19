package com.seha.mvcValidation.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CourseCodeConstraintValidator
        implements ConstraintValidator<CourseCode,String>
{

    private String coursePrefix;

    @Override
    public void initialize(CourseCode constraintAnnotationCourseCode) {

        coursePrefix = constraintAnnotationCourseCode.value();
    }


    @Override
    public boolean isValid(String userInput,
                           ConstraintValidatorContext constraintValidatorContextForAdditionalErrorMsg)
    {
        if (userInput != null){
            return userInput.startsWith(coursePrefix);
        }
        return true;
    }

}
