package com.ashish.app.courseservicesep25.dto;

import com.ashish.app.courseservicesep25.annotation.CourseTypeValidation;
import com.ashish.app.courseservicesep25.enums.CourseType;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseRequestDTO {

    @NotBlank(message = "Course name should not be NULL or Empty")
    private String courseName;
    @NotBlank(message = "description should not be empty")
    @Size(min = 5, message = "Description must be greater than 5 characters")
    private String courseDescription;
    @NotEmpty(message = "TrainName must be defined")
    private String trainerName;
    @NotNull(message = "Description must not be NULL")
    private String duration;
    @JsonFormat(pattern = "dd-MM-yyyy")
    @Past(message = "Start date should be greater than or equal to current date")
    private Date startDate;
//    @CourseTypeValidation /// commenting custom annotation for now
    private CourseType courseType; // Live or Recording
    @Min(value = 1500, message = "course price cannot be less than 1500")
    @Max(value = 5000, message = "course price cannot be more than 5000")
    private double fees;
    private boolean isCertificateAvailable;
    @Email(message = "invalid email address")
    private String emailId;
    @Pattern(regexp = "^[0-9]{10}$")
    private String phoneNumber;
}
