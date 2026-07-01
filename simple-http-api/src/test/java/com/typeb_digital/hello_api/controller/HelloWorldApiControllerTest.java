package com.typeb_digital.hello_api.controller;

import com.typeb_digital.hello_api.handler.GlobalExceptionHandler;
import com.typeb_digital.hello_api.service.impl.HelloWorldApiServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Title: HelloWorldApiControllerTest Class
 * Description: This is the unit tests class for hello world greeting endpoint
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */

@WebMvcTest(HelloWorldApiController.class)
@Import({HelloWorldApiServiceImpl.class, GlobalExceptionHandler.class})
class HelloWorldApiControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @ValueSource(strings = {"alice", "Alice", "Bindu", "Cathy", "Fernando", "a"})
    void shouldReturn200_WhenNameStartsInFirstHalfOfAlphabet(String name) throws Exception {
        String expectedFormattedName = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();

        mockMvc.perform(get("/hello-world").param("name", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello " + expectedFormattedName));
    }

    @ParameterizedTest
    @ValueSource(strings = {"nina", "Zebra", "n", "Z"})
    void shouldReturn400_WhenNameStartsInSecondHalfOfAlphabet(String name) throws Exception {
        mockMvc.perform(get("/hello-world").param("name", name))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "123", "!@#"})
    void shouldReturn400_WhenNameIsInvalidOrSpecialCharacters(String name) throws Exception {
        mockMvc.perform(get("/hello-world").param("name", name))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void shouldReturn400_WhenNameParameterIsMissing() throws Exception {
        mockMvc.perform(get("/hello-world"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }
}
