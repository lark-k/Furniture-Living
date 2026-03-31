package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.SpuInfoEntity;
import com.lk.furniture_living.commodity.entity.vo.SpuSaveVO;

import java.util.Map;

/**
 * 商品 spu 信息
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-29 11:18:12
 */
public interface SpuInfoService extends IService<SpuInfoEntity> {

    PageUtils queryPage(Map<String, Object> params);

    /**
     * 保存spu的基本信息
     * @param spuInfoEntity spu基本信息实体
     */
    void saveSpuBaseInfo(SpuInfoEntity spuInfoEntity);

    /**
     * 保存spu全部信息
     * @param spuSaveVO 需要保存的spu全部的数据
     */
    void saveSpuInfo(SpuSaveVO spuSaveVO);

    /**
     * 根据检索条件查询spu信息
     * @param params 检索条件
     */
    PageUtils queryPageByCondition(Map<String, Object> params);

    /**
     * 上架
     */
    void up(Long spuId);

    /**
     * 下架
     */
    void down(Long spuId);
}

