package com.stockMaster;

import com.stockMaster.entity.*;
import com.stockMaster.mapper.*;
import com.stockMaster.service.impl.RoleServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RoleServiceTest {

    @InjectMocks
    private RoleServiceImpl roleService;

    @Mock
    private RoleMapper roleMapper;

    private RolePermission rolePermission;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        rolePermission = new RolePermission();
        rolePermission.setPermissionList("[1, 2, 3]");
    }

    @Test
    void testGetRoleList() {
        List<Role> roles = new ArrayList<>();
        Role role1 = new Role();
        role1.setId(1L);
        role1.setRoleName("Admin");

        Role role2 = new Role();
        role2.setId(2L);
        role2.setRoleName("User");

        roles.add(role1);
        roles.add(role2);

        when(roleMapper.getRoleList()).thenReturn(roles);

        List<Role> result = roleService.getRoleList();

        assertEquals(2, result.size());
        assertEquals("Admin", result.get(0).getRoleName());
        verify(roleMapper, times(1)).getRoleList();
    }

    @Test
    void testGetPermissionList() {
        when(roleMapper.getPermissionList(1L)).thenReturn(rolePermission);

        Permission p1 = new Permission();
        p1.setId(1L);
        p1.setName("READ");

        Permission p2 = new Permission();
        p2.setId(2L);
        p2.setName("WRITE");

        Permission p3 = new Permission();
        p3.setId(3L);
        p3.setName("DELETE");

        when(roleMapper.getPermissionById(1L)).thenReturn(p1);
        when(roleMapper.getPermissionById(2L)).thenReturn(p2);
        when(roleMapper.getPermissionById(3L)).thenReturn(p3);

        List<Permission> result = roleService.getPermissionList(1L);

        assertEquals(3, result.size());
        assertEquals("READ", result.get(0).getName());
        assertEquals("WRITE", result.get(1).getName());
        assertEquals("DELETE", result.get(2).getName());

        verify(roleMapper, times(1)).getPermissionList(1L);
        verify(roleMapper, times(1)).getPermissionById(1L);
        verify(roleMapper, times(1)).getPermissionById(2L);
        verify(roleMapper, times(1)).getPermissionById(3L);
    }

}
