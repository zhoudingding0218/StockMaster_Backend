package com.stockMaster.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class ResetPassword implements Serializable {

    //员工id
    private String email;

    //新密码
    private String newPassword;

    //确认密码
    private String confirmPassword;

}
