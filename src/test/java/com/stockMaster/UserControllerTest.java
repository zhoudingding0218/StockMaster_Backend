package com.stockMaster;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.controller.SalesOrderController;
import com.stockMaster.controller.UserController;
import com.stockMaster.dto.SalesOrderDto;
import com.stockMaster.dto.UserDto;
import com.stockMaster.dto.UserLogin;
import com.stockMaster.dto.UserQuery;
import com.stockMaster.entity.User;
import com.stockMaster.properties.JwtProperties;
import com.stockMaster.service.SalesOrderService;
import com.stockMaster.service.UserService;
import com.stockMaster.vo.LoginVo;
import com.stockMaster.vo.UserVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class UserControllerTest {
    @Mock
    private UserService userService;

    @Mock
    private JwtProperties jwtProperties;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(jwtProperties.getAdminSecretKey()).thenReturn("mySecretKey");
        when(jwtProperties.getAdminTtl()).thenReturn(3600000L);
    }

    @Test
    void testUserLogin() {
        UserLogin loginRequest = new UserLogin();
        loginRequest.setEmail("dfhdbfh@outlook.com");
        loginRequest.setPassword("123456");

        User mockUser = new User();
        mockUser.setId(1L);

        when(userService.login(loginRequest)).thenReturn(mockUser);
        R<LoginVo> result = userController.login(loginRequest);

        assertEquals(1L, result.getData().getId());
    }

    @Test
    void testGetUserList() {
        UserQuery userQuery = new UserQuery();
        PageResult pageResult = new PageResult();
        when(userService.getUserList(userQuery)).thenReturn(pageResult);
        R<PageResult> result = userController.getUserList(userQuery);
        assertEquals(pageResult, result.getData());
    }

    @Test
    void testSaveUser() {
        UserDto userDto = new UserDto();
        R<String> result = userController.save(userDto);
        assertEquals("User added successfully", result.getData());
    }

    @Test
    void testGetUserInfo() {
        Long userId = 1L;
        UserVo userVo = new UserVo();
        when(userService.getUserInfo(userId)).thenReturn(userVo);
        R<UserVo> result = userController.getUserInfo(userId);
        assertEquals(userVo, result.getData());
    }

    @Test
    void testUpdateUserInfo() {
        UserDto user = new UserDto();
        R<String> result = userController.update(user);
        assertEquals("User updated successfully", result.getData());
    }

    @Test
    void testDelete() {
        String email = "dfhdbfh@outlook.com";
        R<String> result = userController.delete(email);
        assertEquals("User delete successfully", result.getData());
    }

    @Test
    void testGetRole() {
        String roleName = "Admin";
        when(userService.getRole()).thenReturn(roleName);
        R<String> result = userController.getRole();
        assertEquals(roleName, result.getData());
    }
}
