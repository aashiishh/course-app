package com.ashish.app.courseservicesep25.enums;

public enum CourseName {
    C("C++"),
    JAVA("JAVA"),
    PYTHON("Python"),
    CSS("css"),
    JAVASCRIPT("js");

    private final String courseName;

    CourseName(String name){
        this.courseName = name;
    }
}
