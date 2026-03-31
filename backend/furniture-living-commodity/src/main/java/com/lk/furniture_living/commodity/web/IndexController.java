package com.lk.furniture_living.commodity.web;

import com.lk.furniture_living.commodity.entity.CategoryEntity;
import com.lk.furniture_living.commodity.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/31 19:45
 * 家居生活首页访问入口
 * http://localhost:9090/ 或 http://localhost:9090/index.html
 */
@Controller
public class IndexController {
    @Resource
    private CategoryService categoryService;

    @RequestMapping({"/", "/index.html"})
    public String index(Model model) {
        List<CategoryEntity> level1Categories = categoryService.getLevel1Categories();
        model.addAttribute("categories", level1Categories);
        return "index";
    }
}
