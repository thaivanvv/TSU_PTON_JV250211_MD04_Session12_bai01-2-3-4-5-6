package com.sesson12.globalException;

import com.sesson12.customException.CustomException;
import com.sesson12.model.dto.response.DataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<DataResponse<String>> handleCustomException(CustomException e){
        return new ResponseEntity<>(DataResponse.<String>builder()
                .message(e.getMessage())
                .data(null)
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .build(),  HttpStatus.OK);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<?> handleNoResourceFoundException(NoResourceFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                DataResponse.builder()
                        .message(e.getMessage())
                        .data(e.getMessage())
                        . status(HttpStatus.NOT_FOUND)
                        .build()
        );
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> notSuchElement(NoSuchElementException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(HttpServerErrorException.class)
    public ResponseEntity<String> handleHttpServerErrorException(HttpServerErrorException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<DataResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        Map<String,String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach((fieldError) -> {errors.put(fieldError.getField(),fieldError.getDefaultMessage());});
        return new ResponseEntity<>(DataResponse.builder()
                .message(e.getMessage())
                .data(errors)
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .build(),  HttpStatus.OK);
    }
}
