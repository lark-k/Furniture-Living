package com.lk.furniture_living.commodity.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.lk.furniture_living.commodity.entity.AttrAttrgroupRelationEntity;
import com.lk.furniture_living.commodity.entity.AttrEntity;
import com.lk.furniture_living.commodity.entity.AttrGroupWithAttrsVO;
import com.lk.furniture_living.commodity.service.AttrAttrgroupRelationService;
import com.lk.furniture_living.commodity.service.CategoryService;
import com.lk.furniture_living.commodity.service.impl.AttrAttrgroupRelationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lk.furniture_living.commodity.entity.AttrgroupEntity;
import com.lk.furniture_living.commodity.service.AttrgroupService;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.R;

import javax.annotation.Resource;


/**
 * 家居商品属性分组
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-22 20:42:32
 */
@RestController
@RequestMapping("commodity/attrgroup")
public class AttrgroupController {
    @Autowired
    private AttrgroupService attrgroupService;

    @Resource
    private CategoryService categoryService;
    @Resource
    private AttrAttrgroupRelationService attrAttrgroupRelationService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("commodity:attrgroup:list")
    public R list(@RequestParam Map<String, Object> params) {
        PageUtils page = attrgroupService.queryPage(params);

        return R.ok().put("page", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/list/{categoryId}")
//    @RequiresPermissions("commodity:attrgroup:list")
    public R list(@RequestParam Map<String, Object> params, @PathVariable(value = "categoryId") Long categoryId) {
        PageUtils page = attrgroupService.queryPage(params, categoryId);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
//    @RequiresPermissions("commodity:attrgroup:info")
    public R info(@PathVariable("id") Long id) {
        AttrgroupEntity attrgroup = attrgroupService.getById(id);
        Long[] cascadedCategoryId = categoryService.getCascadedCategoryId(attrgroup.getCategoryId());
        attrgroup.setCascaderCategoryId(cascadedCategoryId);
        return R.ok().put("attrgroup", attrgroup);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("commodity:attrgroup:save")
    public R save(@RequestBody AttrgroupEntity attrgroup) {
        attrgroupService.save(attrgroup);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("commodity:attrgroup:update")
    public R update(@RequestBody AttrgroupEntity attrgroup) {
        attrgroupService.updateById(attrgroup);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("commodity:attrgroup:delete")
    public R delete(@RequestBody Long[] ids) {
        attrgroupService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

    @RequestMapping("{attrGroupId}/attr/relation")
    public R getGroupRelationAttr(@PathVariable(value = "attrGroupId") Long attrGroupId) {
        List<AttrEntity> attrEntities = attrgroupService.getGroupRelationAttr(attrGroupId);
        return R.ok().put("data", attrEntities);
    }

    @RequestMapping("/attr/relation/delete")
    public R batchDeleteRelation(@RequestBody AttrAttrgroupRelationEntity[] attrAttrgroupRelationEntities) {
        attrgroupService.batchDeleteRelation(attrAttrgroupRelationEntities);
        return R.ok();
    }

    /**
     * 显示可以关联的基本属性
     *
     * @param params
     * @param attrGroupId
     * @return
     */
    @RequestMapping("{attrGroupId}/noattr/relation")
    public R showAllowRelation(@RequestParam Map<String, Object> params,
                               @PathVariable(value = "attrGroupId") Long attrGroupId) {

        PageUtils page = attrgroupService.showAllowRelation(params, attrGroupId);
        return R.ok().put("page", page);
    }

    /**
     * 批量增加属性-属性组之间的关系
     *
     * @param attrAttrgroupRelationEntities
     * @return
     */
    @RequestMapping("/attr/relation")
    public R addRelation(@RequestBody AttrAttrgroupRelationEntity[] attrAttrgroupRelationEntities) {
        attrAttrgroupRelationService.saveBatch(Arrays.asList(attrAttrgroupRelationEntities));
        return R.ok();
    }

    /**
     * 根据分类id得到所关联的所有属性组以及每个属性组下关联的基本属性
     *
     * @param categoryId 分类id
     * @return
     */
    @RequestMapping("/{catalogId}/withattr")
    public R getAttrGroupWithAttr(@PathVariable(value = "catalogId") Long categoryId) {
        List<AttrGroupWithAttrsVO> attrGroupWithAttrsVOS = attrgroupService.getAttrGroupWithAttr(categoryId);
        return R.ok().put("data", attrGroupWithAttrsVOS);

    }
}
