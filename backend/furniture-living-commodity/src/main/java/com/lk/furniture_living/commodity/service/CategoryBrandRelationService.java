package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.CategoryBrandRelationEntity;

import java.util.Map;

/**
 * 品牌分类关联表
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-23 20:57:27
 */
public interface CategoryBrandRelationService extends IService<CategoryBrandRelationEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

