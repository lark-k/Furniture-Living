package com.lk.furniture_living.commodity.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.SpuInfoDescDao;
import com.lk.furniture_living.commodity.entity.SpuInfoDescEntity;
import com.lk.furniture_living.commodity.service.SpuInfoDescService;


@Service("spuInfoDescService")
public class SpuInfoDescServiceImpl extends ServiceImpl<SpuInfoDescDao, SpuInfoDescEntity> implements SpuInfoDescService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<SpuInfoDescEntity> page = this.page(
                new Query<SpuInfoDescEntity>().getPage(params),
                new QueryWrapper<SpuInfoDescEntity>()
        );

        return new PageUtils(page);
    }

    @Override
    public void saveDesc(SpuInfoDescEntity spuInfoDescEntity) {
        save(spuInfoDescEntity);
    }

}