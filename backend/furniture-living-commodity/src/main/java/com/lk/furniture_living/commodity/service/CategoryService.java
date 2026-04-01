package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.CategoryEntity;
import com.lk.furniture_living.commodity.entity.vo.Catalog2VO;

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

    /**
     * 根据parentId获取分类信息
     * @param parentId  父id
     * @param categories    所有的分类数据
     */
    List<CategoryEntity> getCategoriesByParentId(Long parentId,List<CategoryEntity> categories);

    /**
     * 获取2，3级分类的json数据（满足前端要求的特定格式）
     * 比较难：涉及stream流的list转map，是一种思想！！！
     */
    Map<String, List<Catalog2VO>> getCategoryJson();
}

