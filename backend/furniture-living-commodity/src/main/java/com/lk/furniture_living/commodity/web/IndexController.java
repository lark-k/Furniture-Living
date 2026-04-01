package com.lk.furniture_living.commodity.web;

import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.CategoryEntity;
import com.lk.furniture_living.commodity.entity.SkuInfoEntity;
import com.lk.furniture_living.commodity.entity.vo.Catalog2VO;
import com.lk.furniture_living.commodity.entity.vo.SearchResultVO;
import com.lk.furniture_living.commodity.service.CategoryService;
import com.lk.furniture_living.commodity.service.SkuInfoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.ArrayList;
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
    @Resource
    private SkuInfoService skuInfoService;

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

    /**
     * 首页检索
     *
     * @param params 前端传来的检索条件
     * @param model  用于将数据传给前端
     */
    @RequestMapping("/list.html")
    public String searchList(@RequestParam Map<String, Object> params, Model model) {
        // 分页查询结果
        PageUtils searchResult = skuInfoService.queryPageSearchByCondition(params);
        SearchResultVO searchResultVO = new SearchResultVO();
        searchResultVO.setCommodity((List<SkuInfoEntity>) searchResult.getList());
        searchResultVO.setTotal((long) searchResult.getTotalCount());
        searchResultVO.setPageNum((long) searchResult.getCurrPage());
        searchResultVO.setTotalPages((long) searchResult.getTotalPage());
        ArrayList<Integer> pageNavs = new ArrayList<>();
        for (int i = 1; i <= searchResult.getTotalPage(); i++) {
            pageNavs.add(i);
        }
        searchResultVO.setPageNavs(pageNavs);
        model.addAttribute("result", searchResultVO);
        return "list";
    }
}
