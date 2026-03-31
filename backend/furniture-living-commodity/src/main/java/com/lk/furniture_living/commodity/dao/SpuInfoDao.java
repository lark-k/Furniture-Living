package com.lk.furniture_living.commodity.dao;

import com.lk.furniture_living.commodity.entity.SpuInfoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 商品 spu 信息
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-29 11:18:12
 */
@Mapper
public interface SpuInfoDao extends BaseMapper<SpuInfoEntity> {

    /**
     * 上架
     */
    void up(@Param(value = "spuId") Long spuId);

    /**
     * 下架
     */
    void down(@Param(value = "spuId") Long spuId);
}
