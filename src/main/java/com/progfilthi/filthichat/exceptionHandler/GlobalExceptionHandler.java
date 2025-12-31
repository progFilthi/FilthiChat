package com.progfilthi.filthichat.exceptionHandler;

import com.progfilthi.filthichat.models.dtos.ApiResponseErrorDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //400 - validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseErrorDto> handleValidationException(MethodArgumentNotValidException ex,
                                                                         HttpServletRequest request){
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMsg = error.getDefaultMessage();
            errors.put(fieldName, errorMsg);
        });

        String message = errors.isEmpty() ? "validation failed" : "validation failed" + errors.keySet();

        ApiResponseErrorDto apiResponse = new ApiResponseErrorDto(
                message,
                HttpStatus.BAD_REQUEST.value(),
                request.getRequestURI(),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    //404 - not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseErrorDto> handleResourceNotFoundException(MethodArgumentNotValidException ex,
                                                                               HttpServletRequest request){
        ApiResponseErrorDto apiResponse = new ApiResponseErrorDto(
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                request.getRequestURI(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }

    //409 - conflict
    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<ApiResponseErrorDto> handleResourceConflictException(ResourceConflictException ex,
                                                                               HttpServletRequest request){
        ApiResponseErrorDto apiResponse = new ApiResponseErrorDto(
                ex.getMessage(),
                HttpStatus.CONFLICT.value(),
                request.getRequestURI(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(apiResponse, HttpStatus.CONFLICT);
    }

    //500 - internal server error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseErrorDto> handleGenericException(Exception ex,
                                                                               HttpServletRequest request){
        ApiResponseErrorDto apiResponse = new ApiResponseErrorDto(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                request.getRequestURI(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }


}
