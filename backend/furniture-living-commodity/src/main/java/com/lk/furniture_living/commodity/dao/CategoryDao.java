package com.lk.furniture_living.commodity.dao;

import com.lk.furniture_living.commodity.entity.CategoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品分类表
 * 
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-16 16:30:10
 */
@Mapper
public interface CategoryDao extends BaseMapper<CategoryEntity> {
	
}
