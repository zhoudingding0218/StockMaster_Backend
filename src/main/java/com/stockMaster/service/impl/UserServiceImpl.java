package com.stockMaster.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stockMaster.common.BaseContext;
import com.stockMaster.common.CustomException;
import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.constant.PasswordConstant;
import com.stockMaster.constant.StatusConstant;
import com.stockMaster.dto.UserDto;
import com.stockMaster.dto.UserLogin;
import com.stockMaster.dto.UserQuery;
import com.stockMaster.entity.Permission;
import com.stockMaster.entity.Role;
import com.stockMaster.entity.User;
import com.stockMaster.entity.UserRole;
import com.stockMaster.mapper.RoleMapper;
import com.stockMaster.mapper.UserMapper;
import com.stockMaster.service.RoleService;
import com.stockMaster.service.UserService;
import com.stockMaster.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;

import javax.security.auth.login.AccountNotFoundException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private RoleService roleService;

    @Override
    public User login(UserLogin userLogin) {
        // get the password and encrypt
        String password = userLogin.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        // get user depend on user email
        User user = userMapper.getUserByEmail(userLogin.getEmail());
        // if user not exists
        if(user==null){
            throw new CustomException("This user is not exists");
        }
        // check password
        if(!user.getPassword().equals(password)){
            throw new CustomException("Password error");
        }
        return user;
    }

    @Override
    public PageResult getUserList(UserQuery userQuery) {
        PageHelper.startPage(userQuery.getPage(),userQuery.getPageSize());
        Page<UserVo> userInfo = userMapper.pageQuery(userQuery);
        List<UserVo> records = userInfo.getResult();
        for(int i=0;i<records.size();i++){
            UserVo userVo = records.get(i);
            Long userId = userVo.getId();
            // get roleName
            Long roleId = roleMapper.getUserRole(userId).getRoleId();
            String roleName = roleMapper.getRoleInfo(roleId).getRoleName();
            userVo.setRole(roleName);
            // get permissionList
            List<Permission> permissions= roleService.getPermissionList(roleId);
            userVo.setPermission(permissions);
        }
        return new PageResult(userInfo.getTotal(),records);
    }

    @Override
    @Transactional
    public void save(UserDto userDto) {
        User user = new User();
        BeanUtils.copyProperties(userDto,user);
        String password = DigestUtils.md5DigestAsHex(PasswordConstant.password_default.getBytes());
        user.setPassword(password);
        userMapper.insert(user);
        // add role
        Long roleId = userDto.getRole();
        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setRoleId(roleId);
        userMapper.insertRole(userRole);
    }

    @Override
    public UserVo getUserInfo(Long userId) {
        User user = userMapper.getByUserId(userId);
        UserVo userVo = new UserVo();
        BeanUtils.copyProperties(user,userVo);
        // get roleName
        Long roleId = roleMapper.getUserRole(userId).getRoleId();
        String roleName = roleMapper.getRoleInfo(roleId).getRoleName();
        userVo.setRole(roleName);
        // get permissionList
        List<Permission> permissions= roleService.getPermissionList(roleId);
        userVo.setPermission(permissions);
        return userVo;
    }

    @Override
    public void update(UserDto userDto) {
        // update user info
        userMapper.update(userDto);
        User user = userMapper.getUserByEmail(userDto.getEmail());
        // delete role
        Long userId = user.getId();
        userMapper.deleteRole(userId);
        // add role
        Long roleId = userDto.getRole();
        UserRole userRole = new UserRole();
        userRole.setUserId(userId);
        userRole.setRoleId(roleId);
        userMapper.insertRole(userRole);
    }

    @Override
    @Transactional
    public void deleteByUserId(Long userId) {
        //delete user_role
        userMapper.deleteRole(userId);
        //delete user
        userMapper.deleteByUserId(userId);
    }

    @Override
    public void resetPassword(UserLogin userLogin) {
        // get the user by user email
        User user = userMapper.getUserByEmail(userLogin.getEmail());
        if(user==null){
            throw new CustomException("The user is not exists");
        }
        // reset password
        String password = userLogin.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        user.setPassword(password);
        UserDto userDto = new UserDto();
        BeanUtils.copyProperties(user,userDto);
        userMapper.update(userDto);
    }


}
