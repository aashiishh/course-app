package com.ashish.app.courseservicesep25.annotation;

import com.ashish.app.courseservicesep25.enums.CourseType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

public class CourseTypeValidator implements ConstraintValidator<CourseTypeValidation, CourseType> {

    private final EnumSet<CourseType> allowedValues = EnumSet.of(
            CourseType.LIVE,
            CourseType.RECORDED
    );
    @Override
    public boolean isValid(CourseType courseType, ConstraintValidatorContext context) {
        if (courseType == null) {
            return false;
        }
        return allowedValues.contains(courseType);
    }
}
