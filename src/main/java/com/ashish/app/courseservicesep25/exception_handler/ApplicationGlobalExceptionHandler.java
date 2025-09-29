package com.ashish.app.courseservicesep25.exception_handler;

import com.ashish.app.courseservicesep25.dto.ErrorDTO;
import com.ashish.app.courseservicesep25.dto.ServiceResponse;
import com.ashish.app.courseservicesep25.exception.CourseServiceBusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ApplicationGlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ServiceResponse<?> handleMethodArgumentException(MethodArgumentNotValidException exception) {
        ServiceResponse<?> response = new ServiceResponse<>();
        List<ErrorDTO> errorDTOList = new ArrayList<>();
        exception.getBindingResult()
                .getFieldErrors()
                .forEach((error) -> errorDTOList.add(new ErrorDTO(error.getDefaultMessage())));
        response.setStatus(HttpStatus.BAD_REQUEST);
        response.setError(errorDTOList);
        return response;
    }

    @ExceptionHandler(CourseServiceBusinessException.class)
    public ServiceResponse<?> handleCourseServiceBusinessException(CourseServiceBusinessException exception) {
        ServiceResponse<?> response = new ServiceResponse<>();
        List<ErrorDTO> errorDTOList = new ArrayList<>();
        errorDTOList.add(new ErrorDTO(exception.getMessage()));
        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        response.setError(errorDTOList);
        return response;
    }
}
