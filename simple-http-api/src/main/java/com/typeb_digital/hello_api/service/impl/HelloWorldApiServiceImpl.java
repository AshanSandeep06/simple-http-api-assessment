package com.typeb_digital.hello_api.service.impl;

import com.typeb_digital.hello_api.bean.ResponseBean;
import com.typeb_digital.hello_api.bean.success.SuccessResponseBean;
import com.typeb_digital.hello_api.exception.InvalidInputException;
import com.typeb_digital.hello_api.service.HelloWorldApiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

/**
 * Title: HelloWorldApiServiceImpl
 * Description: This is the hello world api service implementation class
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */

@Service
public class HelloWorldApiServiceImpl implements HelloWorldApiService {
    private final Logger logger = LoggerFactory.getLogger(HelloWorldApiServiceImpl.class);

    @Override
    public ResponseEntity<ResponseBean> getHelloWorldGreeting(String name) {
        String cleanName = name.trim();
        char firstChar = Character.toLowerCase(cleanName.charAt(0));

        // Check if the first character is a letter between a and m
        if (firstChar >= 'a' && firstChar <= 'm') {
            String formattedName = formatName(cleanName);

            logger.info("Successfully formatted the name: {}", formattedName);
            return ResponseEntity.ok(new SuccessResponseBean("Hello " + formattedName));
        } else {
            // Covers n to z as well as numbers and special characters
            logger.warn("Invalid input received for hello world greeting: {}", name);
            throw new InvalidInputException("Invalid Input");
        }
    }

    private String formatName(String name) {
        if (name.length() == 1) {
            logger.info("Formatting single character name: {}", name);
            return name.toUpperCase();
        }

        logger.info("Formatting multi-character name: {}", name);
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }
}
