package com.stockMaster.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.stockMaster.dto.UserLogin;
import com.stockMaster.entity.User;

public interface UserService {

    User login(UserLogin userLogin);
}
