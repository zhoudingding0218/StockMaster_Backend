package com.stockMaster.mapper;

import com.stockMaster.entity.Permission;
import com.stockMaster.entity.RolePermission;
import com.stockMaster.entity.Role;
import com.stockMaster.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RoleMapper {

    @Select("select * from role")
    List<Role> getRoleList();

    @Select("select * from user_role where user_id=#{userId}")
    UserRole getUserRole(Long userId);

    @Select("select * from role where id=#{roleId}")
    Role getRoleInfo(Long roleId);

    @Select("select * from role_permission where role_id=#{roleId}")
    RolePermission getPermissionList(Long roleId);

    @Select("select * from permission where id=#{permissionId}")
    Permission getPermissionById(Long permissionId);
}
