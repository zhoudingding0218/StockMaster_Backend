package com.stockMaster.mapper;

import com.github.pagehelper.Page;
import com.stockMaster.annotation.AutoFill;
import com.stockMaster.dto.UserDto;
import com.stockMaster.dto.UserQuery;
import com.stockMaster.entity.Role;
import com.stockMaster.entity.User;
import com.stockMaster.entity.UserRole;
import com.stockMaster.enumeration.OperationType;
import com.stockMaster.vo.UserVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper{

    Page<UserVo> pageQuery(UserQuery userQuery);

    @Select("select * from user where email = #{email}")
    User getByUserEmail(String email);

    @Select("select * from user where id = #{userId}")
    User getByUserId(Long userId);

    @Select("select email from user")
    List<String> getAllUserList();

    @AutoFill(value = OperationType.INSERT)
    void insert(User user);

    @AutoFill(value = OperationType.INSERT)
    void insertRole(UserRole userRole);

    @AutoFill(value = OperationType.UPDATE)
    void update(UserDto userDto);

    @Delete("delete from user_role where user_id=#{userId}")
    void deleteRole(Long userId);

    @Delete("delete from user where email=#{email}")
    void delteByEmail(String email);

    @Select("select role_name from user_role left join role on user_role.role_id = role.id where user_role.user_id=#{userId}")
    String getRole(Long userId);

}
