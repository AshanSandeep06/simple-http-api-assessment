package com.typeb_digital.hello_api.handler;

import com.typeb_digital.hello_api.bean.error.ErrorResponseBean;
import com.typeb_digital.hello_api.exception.InvalidInputException;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Title: GlobalExceptionHandler Class
 * Description: This is the class for handling global exceptions in whole application
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(value = {Exception.class, RuntimeException.class})
    public ResponseEntity<ErrorResponseBean> handleGeneralExceptions(Exception ex) {
        logger.error("Unexpected error occurred: {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponseBean("An unexpected error occurred"));
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = {
            IllegalArgumentException.class,
            IllegalStateException.class,
            BadRequestException.class,
            MissingServletRequestParameterException.class
    })
    public ResponseEntity<ErrorResponseBean> handleBadRequest(Exception ex) {
        logger.error("Bad request error: {}", ex.getMessage(), ex);

        // Ensure missing parameter returns exactly "Invalid Input"
        String errorMessage = (ex instanceof MissingServletRequestParameterException) ? "Invalid Input" : ex.getMessage();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseBean(errorMessage));
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = InvalidInputException.class)
    public ResponseEntity<ErrorResponseBean> handleInvalidDataExceptions(InvalidInputException ex) {
        logger.error("Error: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseBean(ex.getMessage()));
    }
}
