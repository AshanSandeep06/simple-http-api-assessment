package com.typeb_digital.hello_api.exception;

/**
 * Title: InvalidInputException Class
 * Description: This is an exception class for invalid input data
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */

public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }
}
