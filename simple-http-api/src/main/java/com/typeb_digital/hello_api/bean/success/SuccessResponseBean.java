package com.typeb_digital.hello_api.bean.success;

import com.typeb_digital.hello_api.bean.ResponseBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Title: SuccessResponseBean Class
 * Description: This is the class for success responses
 * Created by Ashan Sandeep on 7/1/2026
 * Email: ashansandeep06@gmail.com
 * Java Version: 21
 */

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class SuccessResponseBean implements ResponseBean {
    private String message;
}
