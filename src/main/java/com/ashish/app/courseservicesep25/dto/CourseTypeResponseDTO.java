package com.ashish.app.courseservicesep25.dto;

import com.ashish.app.courseservicesep25.enums.CourseType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CourseTypeResponseDTO {

    private CourseType courseType;
    private int count;
}
