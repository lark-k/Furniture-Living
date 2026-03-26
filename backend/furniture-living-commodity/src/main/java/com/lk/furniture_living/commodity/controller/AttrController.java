package com.lk.furniture_living.commodity.controller;

import java.util.Arrays;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.lk.furniture_living.commodity.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lk.furniture_living.commodity.entity.AttrEntity;
import com.lk.furniture_living.commodity.service.AttrService;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.R;

import javax.annotation.Resource;


/**
 * 商品属性表
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-24 23:00:24
 */
@RestController
@RequestMapping("commodity/baseattr")
public class AttrController {
    @Autowired
    private AttrService attrService;

    @Resource
    private CategoryService categoryService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("commodity:attr:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = attrService.queryPage(params);

        return R.ok().put("page", page);
    }

    /**
     * 基本属性列表
     */
    @RequestMapping("/list/{categoryId}")
//    @RequiresPermissions("commodity:attr:list")
    public R list(@RequestParam Map<String, Object> params,@PathVariable(value = "categoryId") Long categoryId){
        PageUtils page = attrService.queryPage(params,categoryId);
        return R.ok().put("page", page);
    }

    /**
     * 销售属性列表
     */
    @RequestMapping("/sales/list/{categoryId}")
//    @RequiresPermissions("commodity:attr:list")
    public R salesList(@RequestParam Map<String, Object> params,@PathVariable(value = "categoryId") Long categoryId){
        PageUtils page = attrService.querySalesPage(params,categoryId);
        return R.ok().put("page", page);
    }



    /**
     * 信息
     */
    @RequestMapping("/info/{attrId}")
//    @RequiresPermissions("commodity:attr:info")
    public R info(@PathVariable("attrId") Long attrId){
		AttrEntity attr = attrService.getById(attrId);
        Long[] cascadedCategoryId = categoryService.getCascadedCategoryId(attr.getCategoryId());
        attr.setCascadedCategoryId(cascadedCategoryId);
        return R.ok().put("attr", attr);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("commodity:attr:save")
    public R save(@RequestBody AttrEntity attr){
//		attrService.save(attr);
        attrService.saveAttrAndRelation(attr);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("commodity:attr:update")
    public R update(@RequestBody AttrEntity attr){
		attrService.updateById(attr);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("commodity:attr:delete")
    public R delete(@RequestBody Long[] attrIds){
		attrService.removeByIds(Arrays.asList(attrIds));

        return R.ok();
    }

}
