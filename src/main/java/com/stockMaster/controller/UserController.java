package com.stockMaster.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.stockMaster.common.R;
import com.stockMaster.dto.ResetPassword;
import com.stockMaster.entity.User;
import com.stockMaster.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public R<User> login(HttpServletRequest request,@RequestBody User user){
        // 密码加密处理
        String password = user.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        // 根据用户邮箱查询数据库
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getEmail,user.getEmail());
        User userSearch = userService.getOne(queryWrapper);
        // 没有查询到就返回登录失败
        if(userSearch==null){
            return R.error("登录失败");
        }
        // 查询到就比对密码,密码不一致返回登录失败
        if(!userSearch.getPassword().equals(password)){
            return R.error("密码错误");
        }
        // 查看员工状态，禁用就返回失败
        if(userSearch.getStatus()==0){
            return R.error("账号已禁用");
        }
        // 登录成功就把id存入session
        request.getSession().setAttribute("user",userSearch.getId());
        userSearch.setPassword("****");
        return R.success(userSearch);
    }

    @PostMapping("/logout")
    public R<String> logout(HttpServletRequest request) {
        request.getSession().removeAttribute("user");
        return R.success("退出成功");
    }

    @PutMapping("/updatePassword")
    public R<String> updatePassword(@RequestBody ResetPassword resetPassword) {
        // 先判断密码是否一致
        String newPassword = resetPassword.getNewPassword();
        String confirmPassword = resetPassword.getConfirmPassword();
        if(!newPassword.equals(confirmPassword)){
            return R.error("密码不一致");
        }
        // 判断email是否存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getEmail,resetPassword.getEmail());
        User user = userService.getOne(queryWrapper);
        if (user==null){
            return R.error("账号不存在");
        }
        // 对密码进行加密
        newPassword = DigestUtils.md5DigestAsHex(newPassword.getBytes());
        // 修改密码
        user.setPassword(newPassword);
        userService.updateById(user);
        return R.success("密码修改成功");
    }


}
