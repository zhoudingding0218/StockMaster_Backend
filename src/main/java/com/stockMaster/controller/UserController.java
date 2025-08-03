package com.stockMaster.controller;

import com.stockMaster.common.R;
import com.stockMaster.dto.UserLogin;
import com.stockMaster.entity.User;
import com.stockMaster.properties.JwtProperties;
import com.stockMaster.service.UserService;
import com.stockMaster.utils.JwtUtil;
import com.stockMaster.vo.LoginVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping("/login")
    public R<LoginVo> login(@RequestBody UserLogin userLogin){
        User user = userService.login(userLogin);
        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);
        LoginVo employeeLoginVO = LoginVo.builder()
                .id(user.getId())
                .token(token)
                .build();
        return R.success(employeeLoginVO);
    }

}
