package com.stockMaster.controller;

import com.stockMaster.common.R;
import com.stockMaster.dto.DateDto;
import com.stockMaster.utils.AliOssUtil;
import com.stockMaster.utils.DateUtils;
import com.stockMaster.vo.DateVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@Slf4j
@RequestMapping("/common")
@Api(tags = "公共方法")
public class CommonController {

    @Autowired
    private AliOssUtil aliOssUtil;

    private DateUtils dateUtils;

    public CommonController(AliOssUtil aliOssUtil) {
        this.aliOssUtil = aliOssUtil;
    }


    // upload image to aliyun and return a link
    @PostMapping("/upload")
    @ApiOperation(value = "上传图片")
    public R<String> upload(MultipartFile file) {
        try {
            String originalFileName = file.getOriginalFilename();
            String extension = originalFileName.substring(originalFileName.lastIndexOf("."));
            String objectName = UUID.randomUUID().toString()+extension;
            String filePath = aliOssUtil.upload(file.getBytes(),objectName);
            return R.success(filePath);
        }catch (IOException e){
            log.error("File upload failed");
        }
        return R.error("File upload failed");
    }

    // get dateList depend on type
    @GetMapping("/dateList")
    @ApiOperation(value = "日期列表")
    public R<List<DateVo>> dateList(DateDto dateDto){
        List<DateVo> dateVoList = new ArrayList<>();
        Integer type = dateDto.getType();
        Integer year = dateDto.getYear();
        if(type==1){
            dateVoList = DateUtils.getWeekList(year);
        } else if(type==2) {
            dateVoList = DateUtils.getMonthList(year);
        } else if(type==3) {
            dateVoList.add(DateUtils.getYearRange(year));
        }
        return R.success(dateVoList);
    }
}
