package com.ashish.app.courseservicesep25.controller;

import com.ashish.app.courseservicesep25.enums.CourseType;
import com.ashish.app.courseservicesep25.dto.CourseRequestDTO;
import com.ashish.app.courseservicesep25.dto.CourseResponseDTO;
import com.ashish.app.courseservicesep25.dto.ServiceResponse;
import com.ashish.app.courseservicesep25.service.CourseService;
import com.ashish.app.courseservicesep25.util.AppUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Add new course")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "New course added successfully",
                    // content is optional
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = CourseResponseDTO.class))
                    }),
            @ApiResponse(responseCode = "400", description = "Validation error")
    })
    @PostMapping
    public ServiceResponse<CourseResponseDTO> addCourse(@RequestBody @Valid CourseRequestDTO course) {
        log.info("CourseController::addCourse request payload: {}", AppUtils.convertObjectToJson(course));
        ServiceResponse<CourseResponseDTO> serviceResponse = new ServiceResponse<>(HttpStatus.OK, courseService.onBoardNewCourse(course));
        log.info("CourseController::addCourse response: {}", AppUtils.convertObjectToJson(serviceResponse));
        return serviceResponse;
    }

    @Operation(summary = "Add multiple courses")
    @PostMapping("/add-courses")
    public ServiceResponse<List<CourseResponseDTO>> addCourses(@RequestBody @Valid List<CourseRequestDTO> courses) {
        return new ServiceResponse<>(HttpStatus.CREATED, courseService.addMultipleCourses(courses));
    }

    @Operation(summary = "Get all courses")
    @GetMapping
    public ServiceResponse<List<CourseResponseDTO>> getAllCourses() {
        return new ServiceResponse<>(HttpStatus.OK, courseService.viewAllCourses());
    }

    @Operation(summary = "Find course by courseId")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Course Found",
            // content is optional
            content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = CourseResponseDTO.class))
            }),
            @ApiResponse(responseCode = "400", description = "Course not found for this courseId")
    })
    @GetMapping("/{id}")
    public ServiceResponse<CourseResponseDTO> getCourseByIdInPath(@PathVariable Integer id) {
        return new ServiceResponse<>(HttpStatus.OK, courseService.viewCourseById(id));
    }

    @Operation(summary = "Get number of courses by course type")
    @GetMapping("/getcoursetypecount")
    public ServiceResponse<?> getCourseTypeCount(@RequestParam(required = false) String courseType) {
        if (courseType == null) {
            return new ServiceResponse<>(HttpStatus.OK, courseService.getAllCourseTypeCount());
        }
        return new ServiceResponse<>(HttpStatus.OK, courseService.getCourseTypeCount(CourseType.valueOf(courseType.toUpperCase())));
    }

    @Operation(summary = "Delete course by course Id")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourseById(@PathVariable Integer id) {
        log.info("CourseController::deleteCourseById deleting course with id: {}", id);
        courseService.deleteCourse(id);
        return new ResponseEntity<>("", HttpStatus.NO_CONTENT);
    }

    @Operation(summary = "Update Course by course Id")
    @PutMapping("/{id}")
    public ServiceResponse<CourseResponseDTO> updateCourse(@RequestBody @Valid CourseRequestDTO course, @PathVariable Integer id) {
        log.info("CourseController::updateCourse request payload: {} & id {}", AppUtils.convertObjectToJson(course), id);
        ServiceResponse<CourseResponseDTO> serviceResponse = new ServiceResponse<>(HttpStatus.OK, courseService.updateCourse(id, course));
        log.info("CourseController::updateCourse response body: {}", AppUtils.convertObjectToJson(serviceResponse));
        return serviceResponse;
    }
}
