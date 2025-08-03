package com.stockMaster.service;

import com.stockMaster.entity.Permission;
import com.stockMaster.entity.RolePermission;
import com.stockMaster.entity.Role;

import java.util.List;

public interface RoleService {

    List<Role> getRoleList();

    List<Permission> getPermissionList(Long roleId);
}
