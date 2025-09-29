package com.ashish.app.courseservicesep25.dto;

import com.ashish.app.courseservicesep25.enums.CourseType;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
@Builder
// to avoid null values
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CourseResponseDTO {

    private int courseId;
    private String courseName;
    private String courseDescription;
    private String trainerName;
    private String duration;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private Date startDate;
    private CourseType courseType; // Live or Recording
    private double fees;
    private boolean isCertificateAvailable;
    private String courseUniqueCode;
    private String emailId;
    private String phoneNumber;
}
