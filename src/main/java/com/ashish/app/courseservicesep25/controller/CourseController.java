package com.ashish.app.courseservicesep25.controller;

import com.ashish.app.courseservicesep25.enums.CourseType;
import com.ashish.app.courseservicesep25.dto.CourseRequestDTO;
import com.ashish.app.courseservicesep25.dto.CourseResponseDTO;
import com.ashish.app.courseservicesep25.dto.ServiceResponse;
import com.ashish.app.courseservicesep25.service.CourseService;
import com.ashish.app.courseservicesep25.util.AppUtils;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app/course-service")
public class CourseController {

    private CourseService courseService;
    private Logger log = LoggerFactory.getLogger(CourseController.class);
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ServiceResponse<CourseResponseDTO> addCourse(@RequestBody @Valid CourseRequestDTO course) {
        log.info("CourseController::addCourse request payload: {}", AppUtils.convertObjectToJson(course));
        ServiceResponse<CourseResponseDTO> serviceResponse = new ServiceResponse<>(HttpStatus.OK, courseService.onBoardNewCourse(course));
        log.info("CourseController::addCourse response: {}", AppUtils.convertObjectToJson(serviceResponse));
        return serviceResponse;
    }

    @PostMapping("/add-courses")
    public ServiceResponse<List<CourseResponseDTO>> addCourses(@RequestBody @Valid List<CourseRequestDTO> courses) {
        return new ServiceResponse<>(HttpStatus.CREATED, courseService.addMultipleCourses(courses));
    }

    @GetMapping
    public ServiceResponse<List<CourseResponseDTO>> getAllCourses() {
        return new ServiceResponse<>(HttpStatus.OK, courseService.viewAllCourses());
    }

    @GetMapping("/{id}")
    public ServiceResponse<CourseResponseDTO> getCourseByIdInPath(@PathVariable Integer id) {
        return new ServiceResponse<>(HttpStatus.OK, courseService.viewCourseById(id));
    }

    @GetMapping("/getcoursetypecount")
    public ServiceResponse<?> getCourseTypeCount(@RequestParam(required = false) String courseType) {
        if (courseType == null) {
            return new ServiceResponse<>(HttpStatus.OK, courseService.getAllCourseTypeCount());
        }
        return new ServiceResponse<>(HttpStatus.OK, courseService.getCourseTypeCount(CourseType.valueOf(courseType.toUpperCase())));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourseById(@PathVariable Integer id) {
        log.info("CourseController::deleteCourseById deleting course with id: {}", id);
        courseService.deleteCourse(id);
        return new ResponseEntity<>("", HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ServiceResponse<CourseResponseDTO> updateCourse(@RequestBody @Valid CourseRequestDTO course, @PathVariable Integer id) {
        log.info("CourseController::updateCourse request payload: {} & id {}", AppUtils.convertObjectToJson(course), id);
        ServiceResponse<CourseResponseDTO> serviceResponse = new ServiceResponse<>(HttpStatus.OK, courseService.updateCourse(id, course));
        log.info("CourseController::updateCourse response body: {}", AppUtils.convertObjectToJson(serviceResponse));
        return serviceResponse;
    }
}
