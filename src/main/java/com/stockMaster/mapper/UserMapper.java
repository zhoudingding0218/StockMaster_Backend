package com.stockMaster.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stockMaster.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper{

    @Select("select * from user where email = #{email}")
    User getByUserEmail(String email);
}
