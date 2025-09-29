package com.ashish.app.courseservicesep25.entity;

import com.ashish.app.courseservicesep25.enums.CourseType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "course")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int courseId;
    private String courseName;
    private String courseDescription;
    private String trainerName;
    private String duration;
    private Date startDate;
    @Enumerated(EnumType.STRING)
    private CourseType courseType; // Live or Recording
    private double fees;
    private boolean isCertificateAvailable;
    private String emailId;
    private String phoneNumber;
}
