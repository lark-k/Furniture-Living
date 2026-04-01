package com.lk.furniture_living.commodity.service.impl;

import com.lk.furniture_living.commodity.entity.vo.Catalog2VO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.CategoryDao;
import com.lk.furniture_living.commodity.entity.CategoryEntity;
import com.lk.furniture_living.commodity.service.CategoryService;


@Service("categoryService")
public class CategoryServiceImpl extends ServiceImpl<CategoryDao, CategoryEntity> implements CategoryService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<CategoryEntity> page = this.page(
                new Query<CategoryEntity>().getPage(params),
                new QueryWrapper<CategoryEntity>()
        );

        return new PageUtils(page);
    }

    @Override
    public List<CategoryEntity> listTree() {
        // 获取所有家居的分类信息
        List<CategoryEntity> categoryEntities = list();

        List<CategoryEntity> categoryTree = categoryEntities.stream().filter(categoryEntity -> {
            // 过滤取出所有的1级分类
            return categoryEntity.getParentId() == 0;
        }).map(categoryEntity -> {
            // 映射挂载所有的子分类（包含递归操作）
            categoryEntity.setChildrenCategories(getChildrenCategories(categoryEntity, categoryEntities));
            return categoryEntity;
        }).sorted((categoryEntity1, categoryEntity2) -> {
            // 按照sort字段升序排序
            return (categoryEntity1.getSort() == null ? 0 : categoryEntity1.getSort())
                    - (categoryEntity2.getSort() == null ? 0 : categoryEntity2.getSort());
        }).collect(Collectors.toList());
        return categoryTree;
    }

    /**
     * 找到categoryId 的所有父类id,
     */
    @Override
    public Long[] getCascadedCategoryId(Long categoryId) {
        List<Long> cascadedCategoryId = new ArrayList<>();
        getParentCategoryId(categoryId, cascadedCategoryId);
        //将顺序翻转
        Collections.reverse(cascadedCategoryId);
        return cascadedCategoryId.toArray(new Long[cascadedCategoryId.size()]);
    }

    @Override
    public List<CategoryEntity> getLevel1Categories() {
        QueryWrapper<CategoryEntity> wrapper = new QueryWrapper<>();
        wrapper.eq("parent_id", 0);
        List<CategoryEntity> oneLevelCategories = this.list(wrapper);
        return oneLevelCategories;
    }

    @Override
    public List<CategoryEntity> getCategoriesByParentId(Long parentId, List<CategoryEntity> categories) {
        return categories.stream().filter(categoryEntity -> categoryEntity.getParentId().equals(parentId)).collect(Collectors.toList());
    }

    @Override
    public Map<String, List<Catalog2VO>> getCategoryJson() {
        // 获取所有的分类信息
        List<CategoryEntity> allCategories = list();
        // 获取1级分类
        List<CategoryEntity> category1Level = getCategoriesByParentId(0L, allCategories);
        // 遍历1级分类后收集为map
        Map<String, List<Catalog2VO>> categoryJsonMap = category1Level.stream().collect(Collectors.toMap(
                k -> k.getId().toString(),
                (v) -> {
                    // 获取2级分类
                    List<CategoryEntity> category2Level = getCategoriesByParentId(v.getId(), allCategories);
                    List<Catalog2VO> catalog2VOS = category2Level.stream().map((l2) -> {
                        Catalog2VO catalog2VO = new Catalog2VO();
                        catalog2VO.setCatalog1Id(v.getId());
                        catalog2VO.setCatalog3List(null);
                        catalog2VO.setId(l2.getId());
                        catalog2VO.setName(l2.getName());
                        // 获取3级分类
                        List<CategoryEntity> category3Level = getCategoriesByParentId(l2.getId(), allCategories);
                        List<Catalog2VO.catalog3VO> catalog3VOS = category3Level.stream().map((l3) -> {
                            Catalog2VO.catalog3VO catalog3VO = new Catalog2VO.catalog3VO();
                            catalog3VO.setCatalog2Id(l2.getId());
                            catalog3VO.setId(l3.getId());
                            catalog3VO.setName(l3.getName());
                            return catalog3VO;
                        }).collect(Collectors.toList());
                        catalog2VO.setCatalog3List(catalog3VOS);
                        return catalog2VO;
                    }).collect(Collectors.toList());
                    return catalog2VOS;
                }
        ));
        return categoryJsonMap;
    }

    /**
     * 该方法递归的找到categoryId 的所有父分类id, 并存放到categories
     * 注意得到的所有分类id是一个逆序的
     *
     * @param categoryId
     * @param categories
     * @return
     */
    private List<Long> getParentCategoryId(Long categoryId, List<Long> categories) {
        CategoryEntity categoryEntity = this.getById(categoryId);
        //1、将当前分类id 放入categories 数组
        categories.add(categoryId);
        if (categoryEntity.getParentId() != 0) {
            getParentCategoryId(categoryEntity.getParentId(), categories);
        }
        return categories;
    }


    /**
     * 递归挂载所有的子分类
     *
     * @param root 顶部分类
     * @param all  所有分类信息
     * @return
     */
    public List<CategoryEntity> getChildrenCategories(CategoryEntity root, List<CategoryEntity> all) {
        List<CategoryEntity> categoryEntities = all.stream().filter(categoryEntity -> {
            // 过滤出root的所有子分类
            return categoryEntity.getParentId().equals(root.getId());
        }).map(categoryEntity -> {
            // 递归挂载所有的子分类
            categoryEntity.setChildrenCategories(getChildrenCategories(categoryEntity, all));
            return categoryEntity;
        }).sorted((category1, category2) -> {
            // 按照sort字段升序排序
            return (category1.getSort() == null ? 0 : category1.getSort())
                    - (category2.getSort() == null ? 0 : category2.getSort());
        }).collect(Collectors.toList());
        return categoryEntities;
    }
}