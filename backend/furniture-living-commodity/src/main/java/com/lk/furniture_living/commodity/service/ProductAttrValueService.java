package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.ProductAttrValueEntity;

import java.util.Map;

/**
 * spu 基本属性值
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-30 20:16:50
 */
public interface ProductAttrValueService extends IService<ProductAttrValueEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

