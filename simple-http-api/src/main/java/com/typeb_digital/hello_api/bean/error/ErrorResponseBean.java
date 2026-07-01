package com.typeb_digital.hello_api.bean.error;

import com.typeb_digital.hello_api.bean.ResponseBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Title: ErrorResponseBean Class
 * Description: This is the class for error responses
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ErrorResponseBean implements ResponseBean {
    private String error;
}
