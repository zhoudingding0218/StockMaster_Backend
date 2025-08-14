package com.stockMaster;

import com.github.pagehelper.Page;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.*;
import com.stockMaster.entity.*;
import com.stockMaster.mapper.*;
import com.stockMaster.service.RoleService;
import com.stockMaster.service.impl.UserServiceImpl;
import com.stockMaster.vo.UserVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.util.DigestUtils;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @InjectMocks
    private UserServiceImpl userService;

    @Mock
    private UserMapper userMapper;

    @Mock
    private RoleMapper roleMapper;

    @Mock
    private RoleService roleService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveUser() {
        UserDto userDto = new UserDto();
        userDto.setEmail("test@example.com");
        userDto.setUsername("Test User");
        userDto.setRole(1L);

        doAnswer(invocation -> {
            User user = invocation.getArgument(0);
            user.setId(100L);
            return null;
        }).when(userMapper).insert(any(User.class));

        doNothing().when(userMapper).insertRole(any(UserRole.class));

        userService.save(userDto);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userMapper, times(1)).insert(userCaptor.capture());
        User savedUser = userCaptor.getValue();
        assertEquals("test@example.com", savedUser.getEmail());
        assertEquals(1, savedUser.getStatus());
        assertEquals(DigestUtils.md5DigestAsHex("123456".getBytes()), savedUser.getPassword());

        verify(userMapper, times(1)).insertRole(any(UserRole.class));
    }

    @Test
    void testLoginSuccess() {
        String rawPassword = "123456";
        String md5Password = DigestUtils.md5DigestAsHex(rawPassword.getBytes());

        UserLogin login = new UserLogin();
        login.setEmail("test@example.com");
        login.setPassword(rawPassword);

        User mockUser = new User();
        mockUser.setEmail("test@example.com");
        mockUser.setPassword(md5Password);
        mockUser.setStatus(1);

        when(userMapper.getByUserEmail("test@example.com")).thenReturn(mockUser);

        User result = userService.login(login);
        assertNotNull(result);
        assertEquals("test@example.com", result.getEmail());
    }

    @Test
    void testLoginWrongPassword() {
        UserLogin login = new UserLogin();
        login.setEmail("test@example.com");
        login.setPassword("wrong");

        User mockUser = new User();
        mockUser.setPassword(DigestUtils.md5DigestAsHex("123456".getBytes()));
        mockUser.setStatus(1);

        when(userMapper.getByUserEmail("test@example.com")).thenReturn(mockUser);

        Exception exception = assertThrows(RuntimeException.class, () -> userService.login(login));
        assertTrue(exception.getMessage().contains("密码错误"));
    }

    @Test
    void testGetUserList() {
        UserQuery query = new UserQuery();
        query.setPage(1);
        query.setPageSize(10);

        UserVo userVo = new UserVo();
        userVo.setId(1L);

        List<UserVo> userList = Collections.singletonList(userVo);

        Page<UserVo> page = new Page<>();
        page.add(userVo);
        page.setTotal(1);

        when(userMapper.pageQuery(any(UserQuery.class))).thenReturn(page);
        when(roleMapper.getUserRole(1L)).thenReturn(new UserRole(){{
            setRoleId(10L);
        }});
        when(roleMapper.getRoleInfo(10L)).thenReturn(new Role(){{
            setRoleName("Admin");
        }});
        when(roleService.getPermissionList(10L)).thenReturn(Collections.singletonList(new Permission()));

        PageResult result = userService.getUserList(query);
        List<UserVo> records = result.getRecords();
        assertEquals(1, result.getTotal());
        assertEquals("Admin", records.get(0).getRole());
        assertEquals(1,records.get(0).getPermission().size());
    }

}
