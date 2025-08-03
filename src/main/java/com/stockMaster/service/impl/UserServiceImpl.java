package com.stockMaster.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.stockMaster.common.CustomException;
import com.stockMaster.common.R;
import com.stockMaster.dto.UserLogin;
import com.stockMaster.entity.User;
import com.stockMaster.mapper.UserMapper;
import com.stockMaster.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import javax.security.auth.login.AccountNotFoundException;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(UserLogin userLogin) {
        // 密码加密处理
        String password = userLogin.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        // 根据用户邮箱查询数据库
        User user = userMapper.getByUserEmail(userLogin.getEmail());
        // 没有查询到就返回登录失败
        if(user==null){
            throw new CustomException("账号不存在");
        }
        // 查询到就比对密码,密码不一致返回登录失败
        if(!user.getPassword().equals(password)){
            throw new CustomException("密码错误");
        }
        // 查看员工状态，禁用就返回失败
        if(user.getStatus()==0){
            throw new CustomException("账号已禁用");
        }
        return user;
    }
}
