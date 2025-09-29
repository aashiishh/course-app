package com.ashish.app.courseservicesep25.service;

import com.ashish.app.courseservicesep25.enums.CourseType;
import com.ashish.app.courseservicesep25.dto.CourseRequestDTO;
import com.ashish.app.courseservicesep25.dto.CourseResponseDTO;
import com.ashish.app.courseservicesep25.dto.CourseTypeResponseDTO;
import com.ashish.app.courseservicesep25.entity.CourseEntity;
import com.ashish.app.courseservicesep25.exception.CourseServiceBusinessException;
import com.ashish.app.courseservicesep25.repository.CourseRepository;
import com.ashish.app.courseservicesep25.util.AppUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
@Slf4j
public class CourseService {

    // Automatically getting Autowired(> Spring 4) if we use @AllArgsConstructor
    private CourseRepository courseRepository;
//    Logger log = LoggerFactory.getLogger(CourseService.class);

    // create course object
    public CourseResponseDTO onBoardNewCourse(CourseRequestDTO course) {
        CourseEntity courseEntity = AppUtils.mapDtoToEntity(course);
        CourseEntity entity = null;
        // info is used for prod
        log.info("CourseService::onBoardNewCourse method execution started...");
        try {
            entity = courseRepository.save(courseEntity);
            // debug is only for developers so, only for lower environment
            log.debug("course entity response from DB {} ", AppUtils.convertObjectToJson(entity));
            CourseResponseDTO courseResponseDTO = AppUtils.mapEntityToDto(entity);
            courseResponseDTO.setCourseUniqueCode(UUID.randomUUID().toString().split("-")[0]);
            log.debug("CourseService::onBoardNewCourse method response {} ", AppUtils.convertObjectToJson(courseResponseDTO));
            log.info("CourseService::onBoardNewCourse method execution ended.");
            return courseResponseDTO;
        } catch (Exception e) {
            // log.error is visible to all levels of logging
            log.error("method execution failed while saving new course {}", e.getMessage());
            throw new CourseServiceBusinessException("Onboarding of new course failed..");
        }
    }

    public List<CourseResponseDTO> addMultipleCourses(List<CourseRequestDTO> courses) {
        // converting dto list to entity list to save in DB
        List<CourseEntity> courseList = courses.stream().map(AppUtils::mapDtoToEntity).toList();
        courseRepository.saveAll(courseList);
        // converting entity list to dto list
        List<CourseResponseDTO> courseResponseList = courseList
                .parallelStream()
                .map(entity -> {
                    CourseResponseDTO courseResponseDTO = AppUtils.mapEntityToDto(entity);
                    courseResponseDTO.setCourseUniqueCode(UUID.randomUUID().toString().split("-")[0]);
                    return courseResponseDTO;
                }).toList();
        return courseResponseList;
    }

    // get all the course
    public List<CourseResponseDTO> viewAllCourses() {
        try {
            return courseRepository.findAll()
                    .stream()
                    .map(AppUtils::mapEntityToDto).toList();
        } catch (Exception e) {
            throw new CourseServiceBusinessException("View all courses failed..");
        }
    }

    public CourseResponseDTO viewCourseById(Integer id) {
        CourseEntity course = courseRepository
                .findById(id)
                .orElseThrow(() -> new CourseServiceBusinessException("Course not found with course id: " + id));
        return AppUtils.mapEntityToDto(course);
    }

    public void deleteCourse(int courseId) {
        log.info("CourseService::deleteCourse method execution started...");
        try {
            log.debug("CourseService::deleteCourse method input {}", courseId);
            courseRepository.deleteById(courseId);
        } catch(Exception ex) {
            log.error("CourseService::deleteCourse error occurred while deleting course {}", ex.getMessage());
            throw new CourseServiceBusinessException("Delete course failed..");
        }
        log.info("CourseService::deleteCourse method execution ended.");
    }

    public CourseResponseDTO updateCourse(int courseId, CourseRequestDTO course) {
        log.info("CourseService::updateCourse method execution started...");
        try {
            log.debug("CourseService::updateCourse request payload {} & id {}", AppUtils.convertObjectToJson(course),  courseId);
            CourseEntity existingCourse = courseRepository
                    .findById(courseId)
                    .orElseThrow(() -> new CourseServiceBusinessException("Course not found with course id: " + courseId));
            log.debug("CourseService::updateCourse getting existing course {}", AppUtils.convertObjectToJson(existingCourse));
            existingCourse.setCourseName(course.getCourseName());
            existingCourse.setCourseDescription(course.getCourseDescription());
            existingCourse.setTrainerName(course.getTrainerName());
            existingCourse.setDuration(course.getDuration());
            existingCourse.setStartDate(course.getStartDate());
            existingCourse.setCourseType(course.getCourseType());
            existingCourse.setFees(course.getFees());
            existingCourse.setCertificateAvailable(course.isCertificateAvailable());
            existingCourse.setEmailId(course.getEmailId());
            existingCourse.setPhoneNumber(course.getPhoneNumber());
            CourseEntity updatedCourse = courseRepository.save(existingCourse);
            CourseResponseDTO courseResponseDTO = AppUtils.mapEntityToDto(updatedCourse);
            log.debug("CourseService::updateCourse getting updated course object as {}", AppUtils.convertObjectToJson(courseResponseDTO));
            log.info("CourseService::updateCourse method execution ended.");
            return courseResponseDTO;
        } catch (Exception ex) {
            log.error("CourseService::updateCourse error occurred while updating course {}", ex.getMessage());
            throw new CourseServiceBusinessException("Update course failed..");
        }
    }

    public CourseTypeResponseDTO getCourseTypeCount(CourseType courseType) {
        long count = courseRepository
                .countByCourseType(courseType);
        return new CourseTypeResponseDTO(courseType, (int)count);
    }

    public List<CourseTypeResponseDTO> getAllCourseTypeCount() {
        /* getting CourseTypeResponseDTO for each courseType from arrayList
         courseDatabase
                .stream()
                .collect(Collectors.groupingBy(Course::getCourseType, Collectors.counting()))
                .entrySet()
                .stream()
                .map(entry -> new CourseTypeResponseDTO(entry.getKey(), entry.getValue().intValue()))
                .collect(Collectors.toList());
                */
        return Arrays
                .stream(CourseType.values())
                .map(courseType -> new CourseTypeResponseDTO(courseType, (int)courseRepository.countByCourseType(courseType)))
                .toList();
    }
}
