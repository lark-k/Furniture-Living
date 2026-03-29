package com.lk.furniture_living.commodity.service.impl;

import com.lk.furniture_living.commodity.entity.vo.SpuSaveVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.SpuInfoDao;
import com.lk.furniture_living.commodity.entity.SpuInfoEntity;
import com.lk.furniture_living.commodity.service.SpuInfoService;


@Service("spuInfoService")
public class SpuInfoServiceImpl extends ServiceImpl<SpuInfoDao, SpuInfoEntity> implements SpuInfoService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<SpuInfoEntity> page = this.page(
                new Query<SpuInfoEntity>().getPage(params),
                new QueryWrapper<SpuInfoEntity>()
        );

        return new PageUtils(page);
    }

    @Override
    public void saveSpuBaseInfo(SpuInfoEntity spuBaseInfoEntity) {
        this.save(spuBaseInfoEntity);
    }

    @Override
    public void saveSpuInfo(SpuSaveVO spuSaveVO) {
        // 1、保存spu的基本信息
        SpuInfoEntity spuBaseInfoEntity = new SpuInfoEntity();
        BeanUtils.copyProperties(spuSaveVO, spuBaseInfoEntity);
        spuBaseInfoEntity.setCreateTime(new Date());
        spuBaseInfoEntity.setUpdateTime(new Date());
        this.saveSpuBaseInfo(spuBaseInfoEntity);
    }

}