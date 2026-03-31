package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.CategoryEntity;

import java.util.List;
import java.util.Map;

/**
 * 商品分类表
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-16 16:30:10
 */
public interface CategoryService extends IService<CategoryEntity> {

    /**
     * 分页查询
     * @param params
     * @return
     */
    PageUtils queryPage(Map<String, Object> params);

    /**
     * 返回所有的分类信息（带有层级关系）
     * @return
     */
    List<CategoryEntity> listTree();

    /**
     * 找到cascadedCategoryId 的[第1级分类id, 第2级分类id, 第3级分类id]
     */
    Long[] getCascadedCategoryId(Long categoryId);

    /**
     * 获取所有的一级分类
     */
    List<CategoryEntity> getLevel1Categories();
}

