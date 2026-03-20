package com.lk.furniture_living.commodity.service.impl;

import org.springframework.stereotype.Service;

import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.BrandDao;
import com.lk.furniture_living.commodity.entity.BrandEntity;
import com.lk.furniture_living.commodity.service.BrandService;


@Service("brandService")
public class BrandServiceImpl extends ServiceImpl<BrandDao, BrandEntity> implements BrandService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        // 增加查询条件
        QueryWrapper queryWrapper = new QueryWrapper<>();
        queryWrapper.like("name", params.get("key"));
        queryWrapper.orderByAsc("sort");
        IPage<BrandEntity> page = this.page(
                new Query<BrandEntity>().getPage(params),
//                new QueryWrapper<BrandEntity>()
                queryWrapper
        );

        return new PageUtils(page);
    }

}