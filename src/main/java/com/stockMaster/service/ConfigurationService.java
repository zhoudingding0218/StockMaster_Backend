package com.stockMaster.service;

import com.stockMaster.entity.Configuration;
import com.stockMaster.vo.ReceiverVo;

import java.util.List;

public interface ConfigurationService {

    List<ReceiverVo> getReceiverList();

    List<Configuration> getConfigurationList(String type);

    void addConfiguration(Configuration configuration);

    void deleteConfiguration(Long id);

}
