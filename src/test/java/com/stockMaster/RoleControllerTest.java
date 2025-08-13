package com.stockMaster;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.controller.ProductController;
import com.stockMaster.controller.RoleController;
import com.stockMaster.dto.ProductQuery;
import com.stockMaster.entity.Permission;
import com.stockMaster.entity.Role;
import com.stockMaster.service.ProductService;
import com.stockMaster.service.RoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class RoleControllerTest {
    @Mock
    private RoleService roleService;

    @InjectMocks
    private RoleController roleController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetRoleList() {
        List<Role> roleList = new ArrayList<>();
        when(roleService.getRoleList()).thenReturn(roleList);
        R<List<Role>> result = roleController.getRoleList();
        assertEquals(roleList, result.getData());
    }

    @Test
    void testGetPermissionList() {
        Long roleId = 1L;
        List<Permission> permissionList = new ArrayList<>();
        when(roleService.getPermissionList(roleId)).thenReturn(permissionList);
        R<List<Permission>> result = roleController.getPermissionByRole(roleId);
        assertEquals(permissionList, result.getData());
    }
}
