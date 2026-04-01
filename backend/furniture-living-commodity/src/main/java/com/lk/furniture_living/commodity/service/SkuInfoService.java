package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.SkuInfoEntity;

import java.util.Map;

/**
 * sku 信息
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-30 21:09:59
 */
public interface SkuInfoService extends IService<SkuInfoEntity> {

    PageUtils queryPage(Map<String, Object> params);

    /**
     * 条件分页检索
     *
     * @param params 查询条件
     */
    PageUtils queryPageByCondition(Map<String, Object> params);

    /**
     * 家居生活首页前端分页查询
     *
     * @param params 查询参数
     */
    PageUtils queryPageSearchByCondition(Map<String, Object> params);


}

