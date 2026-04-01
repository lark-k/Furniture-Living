package com.lk.furniture_living.commodity.service.impl;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.SkuInfoDao;
import com.lk.furniture_living.commodity.entity.SkuInfoEntity;
import com.lk.furniture_living.commodity.service.SkuInfoService;


@Service("skuInfoService")
public class SkuInfoServiceImpl extends ServiceImpl<SkuInfoDao, SkuInfoEntity> implements SkuInfoService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<SkuInfoEntity> page = this.page(
                new Query<SkuInfoEntity>().getPage(params),
                new QueryWrapper<SkuInfoEntity>()
        );

        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPageByCondition(Map<String, Object> params) {
        QueryWrapper<SkuInfoEntity> queryWrapper = new QueryWrapper<>();
        // 获取搜索框中的检索条件
        String key = (String) params.get("key");
        if (StringUtils.isNotBlank(key)) {
            queryWrapper.and((wrapper) -> {
                wrapper.eq("sku_id", key).or().like("sku_name", key);
            });
        }
        // 获取分类id和品牌id
        String catelogId = (String) params.get("catelogId");
        String brandId = (String) params.get("brandId");
        if (StringUtils.isNotBlank(catelogId) && !"0".equalsIgnoreCase(catelogId)) {
            queryWrapper.eq("catalog_id", catelogId);
        }
        if (StringUtils.isNotBlank(brandId) && !"0".equalsIgnoreCase(brandId)) {
            queryWrapper.eq("brand_id", brandId);
        }
        // 获取金额区间
        String priceMin = (String) params.get("min");
        String priceMax = (String) params.get("max");
        if (StringUtils.isNotBlank(priceMin) && !"0".equalsIgnoreCase(priceMin)) {
            // 大于等于这个金额最小值
            queryWrapper.ge("price", priceMin);
        }
        if (StringUtils.isNotBlank(priceMax) && !"0".equalsIgnoreCase(priceMax)) {
            // 小于等于这个金额的最大值
            queryWrapper.le("price", priceMax);
        }
        IPage<SkuInfoEntity> page = this.page(
                new Query<SkuInfoEntity>().getPage(params),
                queryWrapper
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPageSearchByCondition(Map<String, Object> params) {

        QueryWrapper<SkuInfoEntity> wrapper = new QueryWrapper<>();
        // 获取搜索框中的关键字
        String keyword = (String) params.get("keyword");
        if (StringUtils.isNotBlank(keyword)) {
            wrapper.and((queryWrapper) -> {
                queryWrapper.eq("sku_id", keyword).or().like("sku_name", keyword);
            });
        }
        // 获取catalog3id
        String catalog3Id = (String) params.get("catalog3Id");
        if (catalog3Id != null && !"0".equalsIgnoreCase(catalog3Id)) {
            wrapper.eq("catalog_id", catalog3Id);
        }
        String brandId = (String) params.get("brandId");
        if (brandId != null && !"0".equalsIgnoreCase(brandId)) {
            wrapper.eq("brand_id", brandId);
        }
        IPage<SkuInfoEntity> page = this.page(
                new Query<SkuInfoEntity>().getPage(params),
                wrapper
        );
        return new PageUtils(page);
    }

}