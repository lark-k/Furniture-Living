package com.lk.furniture_living.commodity.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/31 19:45
 * 家居生活首页访问入口
 * http://localhost:9090/ 或 http://localhost:9090/index.html
 */
@Controller
public class IndexController {

    @RequestMapping({"/", "/index.html"})
    public String index() {
        return "index";
    }
}
