package com.stockMaster.service.impl;

import com.stockMaster.entity.Permission;
import com.stockMaster.entity.RolePermission;
import com.stockMaster.entity.Role;
import com.stockMaster.mapper.RoleMapper;
import com.stockMaster.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public List<Role> getRoleList() {
        return roleMapper.getRoleList();
    }

    @Override
    public List<Permission> getPermissionList(Long roleId) {
        RolePermission rolePermission = roleMapper.getPermissionList(roleId);
        String permissionList = rolePermission.getPermissionList();
        List<Permission> permissions = new ArrayList<>();
        permissionList = permissionList.replaceAll("\\[|\\]", "");
        List<Long> list = Arrays.stream(permissionList.split(","))
                .map(String::trim)
                .map(Long::valueOf)
                .collect(Collectors.toList());
        for(int i=0;i<list.size();i++){
            Long permissionId = list.get(i);
            Permission permission = roleMapper.getPermissionById(permissionId);
            permissions.add(permission);
        }
        return permissions;
    }

}
