package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.BrandEntity;

import java.util.Map;

/**
 * 家居品牌
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-19 17:19:44
 */
public interface BrandService extends IService<BrandEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

