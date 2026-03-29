package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.SpuInfoDescEntity;

import java.util.Map;

/**
 * 商品 spu 信息介绍
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-29 20:35:03
 */
public interface SpuInfoDescService extends IService<SpuInfoDescEntity> {

    PageUtils queryPage(Map<String, Object> params);

    /**
     * 批量保存spu描述图片
     * @param spuInfoDescEntity spu描述图片实体
     */
    void saveDesc(SpuInfoDescEntity spuInfoDescEntity);
}

