package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.AttrEntity;

import java.util.Map;

/**
 * 商品属性表
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-24 23:00:24
 */
public interface AttrService extends IService<AttrEntity> {

    PageUtils queryPage(Map<String, Object> params);

    void saveAttrAndRelation(AttrEntity attr);

    PageUtils queryPage(Map<String, Object> params, Long categoryId);

    PageUtils querySalesPage(Map<String, Object> params, Long categoryId);
}

