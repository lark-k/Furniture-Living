package com.lk.furniture_living.commodity.controller;

import com.aliyun.oss.OSSClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/20 14:33
 */
@RestController
public class TestController {
    @Resource
    private OSSClient ossClient;

    @RequestMapping("/test")
    private String testOssClient() throws FileNotFoundException {
        FileInputStream fileInputStream = new FileInputStream("C:\\Users\\LK\\OneDrive\\图片\\壁纸\\1773848390235.png");
        ossClient.putObject("furniture-living","水豚噜噜1号.png",fileInputStream);
        return "上传成功";
    }
}
