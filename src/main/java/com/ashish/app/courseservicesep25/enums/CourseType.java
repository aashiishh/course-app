package com.ashish.app.courseservicesep25.enums;


import lombok.Getter;
import lombok.Setter;

@Getter
public enum CourseType {
    LIVE("Live"),
    RECORDED("Recorded");

    private final String courseType;

    CourseType(String courseType) {
        this.courseType = courseType;
    }

}
