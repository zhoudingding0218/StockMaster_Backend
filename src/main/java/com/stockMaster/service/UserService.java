package com.stockMaster.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.UserDto;
import com.stockMaster.dto.UserLogin;
import com.stockMaster.dto.UserQuery;
import com.stockMaster.entity.User;
import com.stockMaster.vo.UserVo;

import java.util.List;

public interface UserService {

    User login(UserLogin userLogin);

    PageResult getUserList(UserQuery userQuery);

    void save(UserDto user);

    UserVo getUserInfo(Long userId);

    void update(UserDto userDto);

    void deleteByEmail(String email);

    String getRole();

    String getUserName();
}
