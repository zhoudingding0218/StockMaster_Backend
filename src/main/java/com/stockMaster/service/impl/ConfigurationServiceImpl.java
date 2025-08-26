package com.stockMaster.service.impl;

import com.stockMaster.common.CustomException;
import com.stockMaster.entity.Configuration;
import com.stockMaster.entity.User;
import com.stockMaster.mapper.ConfigurationMapper;
import com.stockMaster.mapper.ProductMapper;
import com.stockMaster.mapper.UserMapper;
import com.stockMaster.service.ConfigurationService;
import com.stockMaster.vo.ReceiverVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class ConfigurationServiceImpl implements ConfigurationService {

    @Autowired
    private ConfigurationMapper configurationMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ProductMapper productMapper;


    @Override
    public List<ReceiverVo> getReceiverList() {
        List<Configuration> receivers = configurationMapper.getConfigurationList("receiver");
        List<ReceiverVo> result = new ArrayList<>();
        // return the receiver with username, configuration table only save receiver email
        for(int i=0;i<receivers.size();i++){
            Configuration receiver = receivers.get(i);
            ReceiverVo receiverVo = new ReceiverVo();
            BeanUtils.copyProperties(receiver,receiverVo);
            String email = receiver.getName();
            User user = userMapper.getByUserEmail(email);
            receiverVo.setUsername(user.getUsername());
            result.add(receiverVo);
        }
        return result;
    }

    @Override
    public List<Configuration> getProductTypeList() {
        return configurationMapper.getConfigurationList("product_type");
    }

    @Override
    public List<Configuration> getTransactionTypeList() {
        return configurationMapper.getConfigurationList("transaction_type");
    }

    @Override
    public List<String> getUserEmailList() {
        return userMapper.getAllUserList();
    }

    @Override
    public void addConfiguration(Configuration configuration) {
        String type = configuration.getType();
        if(type.equals("transaction_type")) {
            // generate inventory transaction type code
            Integer transactionTypeCode = configurationMapper.getTransactionCode();
            int relateId = transactionTypeCode+1;
            configuration.setRelateId(relateId);
        }
        configurationMapper.insert(configuration);
    }


    @Override
    public void deleteConfiguration(Long id) {
        Configuration configuration = configurationMapper.getById(id);
        String type = configuration.getType();
        String name = configuration.getName();
        if (type.equals("product_type")){
            // check if the product type already used
            List<String> productTypeList = productMapper.getAllTypes();
            if(productTypeList.contains(name)) {
                throw new CustomException("The product type is used cannot delete");
            }
        } else if(type.equals("transaction_type")){
            // check if the transaction type already used
            List<Integer> transactionTypeList = configurationMapper.getAllTransactionType();
            if(transactionTypeList.contains(configuration.getRelateId())){
                throw new CustomException("The transaction type is used cannot delete");
            }
        }
        configurationMapper.deleteById(id);
    }
}
