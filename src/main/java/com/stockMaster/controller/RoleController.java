package com.stockMaster.controller;

import com.stockMaster.common.R;
import com.stockMaster.entity.Permission;
import com.stockMaster.entity.Role;
import com.stockMaster.entity.RolePermission;
import com.stockMaster.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/role")
@Slf4j
public class RoleController {

    @Autowired
    private RoleService roleService;

    // get role list
    @GetMapping("/list")
    public R<List<Role>> getRoleList() {
        List<Role> roleList = roleService.getRoleList();
        return R.success(roleList);
    }

    // get the permissions of role
    @GetMapping("/permission/{roleId}")
    public R<List<Permission>> getPermissionByRole(@PathVariable Long roleId) {
        List<Permission> permissionList = roleService.getPermissionList(roleId);
        return R.success(permissionList);
    }


}
