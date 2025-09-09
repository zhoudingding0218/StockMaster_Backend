package com.stockMaster.controller;

import com.stockMaster.common.R;
import com.stockMaster.entity.Configuration;
import com.stockMaster.service.ConfigurationService;
import com.stockMaster.vo.ReceiverVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/configuration")
@Slf4j
@Api(tags = "配置管理")
public class ConfigurationController {

    @Autowired
    private ConfigurationService configurationService;

    // get receiver list
    @GetMapping("/receiver")
    @ApiOperation(value = "收件人列表")
    public R<List<ReceiverVo>> getReceiverList() {
        List<ReceiverVo> receiverList = configurationService.getReceiverList();
        return R.success(receiverList);
    }

    // get configuration list by type
    @GetMapping("/list/{type}")
    @ApiOperation(value = "配置列表")
    public R<List<Configuration>> getConfigurationList(@PathVariable String type) {
        List<Configuration> configurations = configurationService.getConfigurationList(type);
        return R.success(configurations);
    }

    // add configuration
    @PostMapping
    @ApiOperation(value = "添加配置信息")
    public R<String> addConfiguration(@RequestBody Configuration configuration) {
        configurationService.addConfiguration(configuration);
        return R.success("add configuration successfully!");
    }

    // delete configuration
    @DeleteMapping("/{id}")
    @ApiOperation(value = "删除配置信息")
    public R<String> deleteConfiguration(@PathVariable Long id) {
        configurationService.deleteConfiguration(id);
        return R.success("delete configuration successfully!");
    }


}
