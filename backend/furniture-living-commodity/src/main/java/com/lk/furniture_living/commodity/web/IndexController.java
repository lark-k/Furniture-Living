package com.lk.furniture_living.commodity.web;

import com.lk.furniture_living.commodity.entity.CategoryEntity;
import com.lk.furniture_living.commodity.entity.vo.Catalog2VO;
import com.lk.furniture_living.commodity.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/31 19:45
 */
@Controller
public class IndexController {
    @Resource
    private CategoryService categoryService;

    /**
     * 家居生活首页访问入口
     * http://localhost:9090/ 或 http://localhost:9090/index.html
     *
     * @param model 用于将数据传到thymeleaf页面进行使用
     */
    @RequestMapping({"/", "/index.html"})
    public String index(Model model) {
        List<CategoryEntity> level1Categories = categoryService.getLevel1Categories();
        model.addAttribute("categories", level1Categories);
        return "index";
    }

    /**
     * 以json的方式将前端需要的2，3级分类数据（特定格式）返回
     */
    @ResponseBody
    @RequestMapping("/index/catalog.json")
    public Map<String, List<Catalog2VO>> getCategoryJson() {
        return categoryService.getCategoryJson();
    }
}
