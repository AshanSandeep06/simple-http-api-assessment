package com.typeb_digital.hello_api.service;

import com.typeb_digital.hello_api.bean.ResponseBean;
import org.springframework.http.ResponseEntity;

/**
 * Title: HelloWorldApiService Class
 * Description: This is the hello world api service class
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */
public interface HelloWorldApiService {
    ResponseEntity<ResponseBean> getHelloWorldGreeting(String name);
}
