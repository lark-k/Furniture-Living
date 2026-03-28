package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.AttrAttrgroupRelationEntity;
import com.lk.furniture_living.commodity.entity.AttrEntity;
import com.lk.furniture_living.commodity.entity.AttrGroupWithAttrsVO;
import com.lk.furniture_living.commodity.entity.AttrgroupEntity;

import java.util.List;
import java.util.Map;

/**
 * 家居商品属性分组
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-22 20:42:32
 */
public interface AttrgroupService extends IService<AttrgroupEntity> {

    PageUtils queryPage(Map<String, Object> params);

    PageUtils queryPage(Map<String, Object> params, Long categoryId);

    List<AttrEntity> getGroupRelationAttr(Long attrGroupId);

    void batchDeleteRelation(AttrAttrgroupRelationEntity[] attrAttrgroupRelationEntities);

    /**
     * 显示该属性组允许关联的基本属性
     * @param params    搜索条件
     * @param attrGroupId   属性组id
     * @return
     */
    PageUtils showAllowRelation(Map<String, Object> params, Long attrGroupId);

    /**
     * 根据分类id得到所关联的所有属性组以及每个属性组下关联的基本属性
     * @param categoryId    分类id
     * @return
     */
    List<AttrGroupWithAttrsVO> getAttrGroupWithAttr(Long categoryId);
}

