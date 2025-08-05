package com.stockMaster.controller;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.UserDto;
import com.stockMaster.dto.UserLogin;
import com.stockMaster.dto.UserQuery;
import com.stockMaster.entity.User;
import com.stockMaster.properties.JwtProperties;
import com.stockMaster.service.UserService;
import com.stockMaster.utils.JwtUtil;
import com.stockMaster.vo.LoginVo;
import com.stockMaster.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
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

    @GetMapping("/list")
    public R<PageResult> getUserList(UserQuery userQuery){
        PageResult pageInfo = userService.getUserList(userQuery);
        return R.success(pageInfo);
    }

    @PostMapping()
    public R<String> save(@RequestBody UserDto user){
        userService.save(user);
        return R.success("用户添加成功");
    }

    @GetMapping("/{userId}")
    public R<UserVo> getUserInfo(@PathVariable Long userId){
        UserVo userVo =userService.getUserInfo(userId);
        return R.success(userVo);
    }

    @PutMapping()
    public R<String> update(@RequestBody UserDto userDto){
        userService.update(userDto);
        return R.success("用户信息修改成功");
    }

    @DeleteMapping("/{email}")
    public R<String> update(@PathVariable String email){
        userService.deleteByEmail(email);
        return R.success("用户删除成功");
    }

    @GetMapping("/role")
    public R<String> getRole(){
        String roleName = userService.getRole();
        return R.success(roleName);
    }

}
