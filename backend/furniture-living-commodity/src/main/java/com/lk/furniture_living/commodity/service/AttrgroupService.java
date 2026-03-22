package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.AttrgroupEntity;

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
}

