package com.stockMaster.mapper;

import com.stockMaster.entity.*;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ConfigurationMapper {

    @Select("select * from Configuration where type=#{type} ")
    List<Configuration> getConfigurationList(String type);

    @Insert("insert into Configuration(type,name,relate_id) values (#{type},#{name},#{relateId}) ")
    void insert(Configuration configuration);

    @Select("select * from Configuration where id=#{id} ")
    Configuration getById(Long id);

    @Delete("delete from Configuration where id=#{id}")
    void deleteById(Long id);

    @Select("select distinct type from inventory_transaction")
    List<Integer> getAllTransactionType();

    @Select("select max(relate_id) from Configuration where type = 'transaction_type' ")
    Integer getTransactionCode();

}
