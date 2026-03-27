package com.lk.furniture_living.commodity.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lk.furniture_living.commodity.entity.BrandEntity;
import com.lk.furniture_living.commodity.entity.CategoryEntity;
import com.lk.furniture_living.commodity.service.BrandService;
import com.lk.furniture_living.commodity.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lk.furniture_living.commodity.entity.CategoryBrandRelationEntity;
import com.lk.furniture_living.commodity.service.CategoryBrandRelationService;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.R;

import javax.annotation.Resource;


/**
 * 品牌分类关联表
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-23 20:57:27
 */
@RestController
@RequestMapping("commodity/categorybrandrelation")
public class CategoryBrandRelationController {
    @Autowired
    private CategoryBrandRelationService categoryBrandRelationService;
    @Resource
    private CategoryService categoryService;

    @Resource
    private BrandService brandService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("commodity:categorybrandrelation:list")
    public R list(@RequestParam Map<String, Object> params) {
        PageUtils page = categoryBrandRelationService.queryPage(params);

        return R.ok().put("page", page);
    }

    /**
     * 根据品牌id获取分类和品牌之间的关系
     *
     * @param brandId 品牌id
     * @return
     */
    @RequestMapping(value = "/showRelationByBrandId/{brandId}")
    public R showRelationByBrandId(@PathVariable(value = "brandId") Long brandId) {
        List<CategoryBrandRelationEntity> relationEntities = categoryBrandRelationService.list(new QueryWrapper<CategoryBrandRelationEntity>().eq("brand_id", brandId));
        return R.ok().put("data", relationEntities);
    }

    /**
     * 保存商品分类和品牌的关系表
     */
    @RequestMapping("/relation/save")
//    @RequiresPermissions("commodity:categorybrandrelation:list")
    public R list(@RequestBody CategoryBrandRelationEntity categoryBrandRelation) {
        CategoryEntity categoryEntity = categoryService.getById(categoryBrandRelation.getCategoryId());
        BrandEntity brandEntity = brandService.getById(categoryBrandRelation.getBrandId());
        categoryBrandRelation.setBrandName(brandEntity.getName());
        categoryBrandRelation.setCategoryName(categoryEntity.getName());
        categoryBrandRelationService.save(categoryBrandRelation);
        return R.ok();
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
//    @RequiresPermissions("commodity:categorybrandrelation:info")
    public R info(@PathVariable("id") Long id) {
        CategoryBrandRelationEntity categoryBrandRelation = categoryBrandRelationService.getById(id);

        return R.ok().put("categoryBrandRelation", categoryBrandRelation);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("commodity:categorybrandrelation:save")
    public R save(@RequestBody CategoryBrandRelationEntity categoryBrandRelation) {
        categoryBrandRelationService.save(categoryBrandRelation);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("commodity:categorybrandrelation:update")
    public R update(@RequestBody CategoryBrandRelationEntity categoryBrandRelation) {
        categoryBrandRelationService.updateById(categoryBrandRelation);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("commodity:categorybrandrelation:delete")
    public R delete(@RequestBody Long[] ids) {
        categoryBrandRelationService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

    /**
     * 根据id删除
     */
    @RequestMapping("/deleteByRelationId/{relationId}")
//    @RequiresPermissions("commodity:categorybrandrelation:delete")
    public R deleteById(@PathVariable(value = "relationId") Long relationId) {
        categoryBrandRelationService.removeById(relationId);
        return R.ok();
    }

    /**
     * 根据分类id获取与这个分类id所关联的所有品牌信息
     *
     * @param categoryId
     * @return
     */
    @RequestMapping("/brands/list")
    public R getBrandsByCategoryId(@RequestParam(value = "catId") Long categoryId) {
        List<BrandEntity> brands = categoryBrandRelationService.getBrandsByCategoryId(categoryId);
        return R.ok().put("data", brands);
    }

}
