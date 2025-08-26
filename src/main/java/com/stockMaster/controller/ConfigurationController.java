package com.stockMaster.controller;

import com.stockMaster.common.R;
import com.stockMaster.entity.Configuration;
import com.stockMaster.service.ConfigurationService;
import com.stockMaster.vo.ReceiverVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/configuration")
@Slf4j
public class ConfigurationController {

    @Autowired
    private ConfigurationService configurationService;

    // get receiver list to display
    @GetMapping("/receiver")
    public R<List<ReceiverVo>> getReceiverList() {
        List<ReceiverVo> receivers = configurationService.getReceiverList();
        return R.success(receivers);
    }

    // get product type list to display
    @GetMapping("/productType")
    public R<List<Configuration>> getProductTypeList() {
        List<Configuration> productTypeList = configurationService.getProductTypeList();
        return R.success(productTypeList);
    }

    // get transaction type list to display
    @GetMapping("/transactionType")
    public R<List<Configuration>> getTransactionTypeList() {
        List<Configuration> transactionTypeList = configurationService.getTransactionTypeList();
        return R.success(transactionTypeList);
    }

    // get user email list to display
    @GetMapping("/userEmailList")
    public R<List<String>> getUserEmailList() {
        List<String> emailList = configurationService.getUserEmailList();
        return R.success(emailList);
    }

    // add configuration
    @PostMapping
    public R<String> addConfiguration(@RequestBody Configuration configuration) {
        configurationService.addConfiguration(configuration);
        return R.success("add configuration successfully!");
    }

    // delete configuration
    @DeleteMapping("/{id}")
    public R<String> deleteConfiguration(@PathVariable Long id) {
        configurationService.deleteConfiguration(id);
        return R.success("delete configuration successfully!");
    }


}
