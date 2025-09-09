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
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@Api(tags = "用户管理")
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping("/login")
    @ApiOperation(value = "用户登录")
    public R<LoginVo> login(@RequestBody UserLogin userLogin){
        User user = userService.login(userLogin);
        // After successful login, generate JWT token
        Map<String, Object> claims = new HashMap<>();
        // the claims include userId
        claims.put("userId", user.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);
        // return the token to frontend
        LoginVo employeeLoginVO = LoginVo.builder()
                .id(user.getId())
                .token(token)
                .build();
        return R.success(employeeLoginVO);
    }

    // get user list
    @GetMapping("/list")
    @ApiOperation(value = "用户列表")
    public R<PageResult> getUserList(UserQuery userQuery){
        PageResult pageInfo = userService.getUserList(userQuery);
        return R.success(pageInfo);
    }

    // save user
    @PostMapping()
    @ApiOperation(value = "添加用户")
    public R<String> save(@RequestBody UserDto user){
        userService.save(user);
        return R.success("User added successfully");
    }

    // get user information depend on userId
    @GetMapping("/{userId}")
    @ApiOperation(value = "用户信息")
    public R<UserVo> getUserInfo(@PathVariable Long userId){
        UserVo userVo =userService.getUserInfo(userId);
        return R.success(userVo);
    }

    // update user information
    @PutMapping()
    @ApiOperation(value = "修改用户信息")
    public R<String> update(@RequestBody UserDto userDto){
        userService.update(userDto);
        return R.success("User information updated successfully");
    }

    // delete the user by userId
    @DeleteMapping("/{userId}")
    @ApiOperation(value = "删除用户")
    public R<String> delete(@PathVariable Long userId){
        userService.deleteByUserId(userId);
        return R.success("User delete successfully");
    }

    // update password
    @PutMapping("/resetPassword")
    @ApiOperation(value = "修改密码")
    public R<String> resetPassword(@RequestBody UserLogin userLogin){
        userService.resetPassword(userLogin);
        return R.success("Reset password successfully");
    }


}
