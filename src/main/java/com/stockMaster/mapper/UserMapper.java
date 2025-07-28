package com.stockMaster.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stockMaster.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User>{
}
