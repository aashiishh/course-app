package com.ashish.app.courseservicesep25.util;

import com.ashish.app.courseservicesep25.dto.CourseRequestDTO;
import com.ashish.app.courseservicesep25.dto.CourseResponseDTO;
import com.ashish.app.courseservicesep25.entity.CourseEntity;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class AppUtils {

    public static CourseEntity mapDtoToEntity(CourseRequestDTO courseRequestDTO) {
        if(courseRequestDTO == null) return null;
        return CourseEntity.builder()
                .courseDescription(courseRequestDTO.getCourseDescription())
                .courseName(courseRequestDTO.getCourseName())
                .fees(courseRequestDTO.getFees())
                .duration(courseRequestDTO.getDuration())
                .isCertificateAvailable(courseRequestDTO.isCertificateAvailable())
                .startDate(courseRequestDTO.getStartDate())
                .trainerName(courseRequestDTO.getTrainerName())
                .courseType(courseRequestDTO.getCourseType())
                .emailId(courseRequestDTO.getEmailId())
                .phoneNumber(courseRequestDTO.getPhoneNumber())
                .build();
    }

    public static CourseResponseDTO mapEntityToDto(CourseEntity courseEntity) {
        if(courseEntity == null) return null;
        return CourseResponseDTO.builder()
                .courseId(courseEntity.getCourseId())
                .courseDescription(courseEntity.getCourseDescription())
                .courseName(courseEntity.getCourseName())
                .fees(courseEntity.getFees())
                .duration(courseEntity.getDuration())
                .isCertificateAvailable(courseEntity.isCertificateAvailable())
                .startDate(courseEntity.getStartDate())
                .trainerName(courseEntity.getTrainerName())
                .courseType(courseEntity.getCourseType())
                .emailId(courseEntity.getEmailId())
                .phoneNumber(courseEntity.getPhoneNumber())
                .build();
    }

    public static String convertObjectToJson(Object object) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return null;
    }
}
