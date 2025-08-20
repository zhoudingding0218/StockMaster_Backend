package com.stockMaster.service;

import com.stockMaster.entity.Configuration;
import com.stockMaster.vo.ReceiverVo;

import java.util.List;

public interface ConfigurationService {

    List<ReceiverVo> getReceiverList();

    List<Configuration> getProductTypeList();

    List<Configuration> getTransactionTypeList();

    List<String> getUserEmailList();

    void addConfiguration(Configuration configuration);

    void deleteConfiguration(Long id);

}
