package com.typeb_digital.hello_api.controller;

import com.typeb_digital.hello_api.bean.ResponseBean;
import com.typeb_digital.hello_api.service.HelloWorldApiService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Title: HelloWorldApiController Class
 * Description: This is a class for hello world greeting endpoint
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */

@RestController
@Validated
@RequiredArgsConstructor
@CrossOrigin
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class HelloWorldApiController {
    private final Logger logger = LoggerFactory.getLogger(HelloWorldApiController.class);
    private final HelloWorldApiService helloWorldApiService;

    @GetMapping(value = "/hello-world", name = "Get hello world greeting API")
    public ResponseEntity<ResponseBean> getHelloWorldGreeting(@RequestParam(required = false) String name) throws BadRequestException {
        logger.info("Received request for hello world greeting with name: {}", name);

        if (name == null || name.trim().isEmpty()) {
            logger.warn("Invalid input received for hello world greeting with bad request: {}", name);
            throw new BadRequestException("Invalid Input");
        }

        logger.info("Processing request for hello world greeting with name: {}", name);
        return helloWorldApiService.getHelloWorldGreeting(name);
    }
}
