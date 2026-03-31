package com.lk.furniture_living.commodity.service.impl;

import com.lk.furniture_living.commodity.entity.*;
import com.lk.furniture_living.commodity.entity.vo.*;
import com.lk.furniture_living.commodity.service.*;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.SpuInfoDao;

import javax.annotation.Resource;


/**
 * @author LK
 */
@Service("spuInfoService")
public class SpuInfoServiceImpl extends ServiceImpl<SpuInfoDao, SpuInfoEntity> implements SpuInfoService {
    @Resource
    private SpuInfoDescService spuInfoDescService;
    @Resource
    private SpuImagesService spuImagesService;
    @Resource
    private AttrService attrService;
    @Resource
    private ProductAttrValueService productAttrValueService;
    @Resource
    private SkuInfoService skuInfoService;
    @Resource
    private SkuImagesService skuImagesService;
    @Resource
    private SkuSaleAttrValueService skuSaleAttrValueService;
    @Resource
    private SpuInfoDao spuInfoDao;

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

        // 2、批量保存spu描述图片信息
        SpuInfoDescEntity spuInfoDescEntity = new SpuInfoDescEntity();
        spuInfoDescEntity.setSpuId(spuBaseInfoEntity.getId());
        List<String> decript = spuSaveVO.getDecript();
        if (decript == null || decript.isEmpty()) {
            // 前端没有上传描述图片则给一个默认图片
            spuInfoDescEntity.setDecript("https://furniture-living.oss-cn-hangzhou.aliyuncs.com/2026-03-31/4f52f796-ab3f-4d6a-8349-2a1163c19c80_1773848427912.png");
        } else {
            // 多张描述图片中间用逗号隔开
            spuInfoDescEntity.setDecript(String.join(",", decript));
        }
        spuInfoDescService.saveDesc(spuInfoDescEntity);

        // 3、批量保存spu图片集信息
        SpuImagesEntity spuImagesEntity = new SpuImagesEntity();
        List<String> images = spuSaveVO.getImages();
        if (images == null || images.isEmpty()) {
            // 前端没有上传图片集则给一个默认图片
            spuImagesEntity.setImgUrl("default.jpg");
            spuImagesEntity.setSpuId(spuBaseInfoEntity.getId());
            spuImagesEntity.setDefaultImg(1);
            spuImagesService.save(spuImagesEntity);
        } else {
            // 遍历图片集后批量保存
            List<SpuImagesEntity> spuImagesEntities = images.stream().map((image) -> {
                SpuImagesEntity entity = new SpuImagesEntity();
                entity.setImgUrl(image);
                entity.setSpuId(spuBaseInfoEntity.getId());
                entity.setDefaultImg(0);
                return entity;
            }).collect(Collectors.toList());
            spuImagesService.saveBatch(spuImagesEntities);
        }

        // 4、保存spu基本属性信息
        List<BaseAttrs> baseAttrs = spuSaveVO.getBaseAttrs();
        if (!baseAttrs.isEmpty()) {
            List<ProductAttrValueEntity> productAttrValueEntities = baseAttrs.stream().map((baseAttr) -> {
                ProductAttrValueEntity productAttrValueEntity = new ProductAttrValueEntity();
                productAttrValueEntity.setSpuId(spuBaseInfoEntity.getId());
                productAttrValueEntity.setAttrId(baseAttr.getAttrId());
                productAttrValueEntity.setAttrSort(0);
                productAttrValueEntity.setQuickShow(baseAttr.getShowDesc());
                productAttrValueEntity.setAttrValue(baseAttr.getAttrValues());
                AttrEntity attrEntity = attrService.getById(baseAttr.getAttrId());
                productAttrValueEntity.setAttrName(attrEntity.getAttrName());
                return productAttrValueEntity;
            }).collect(Collectors.toList());
            productAttrValueService.saveBatch(productAttrValueEntities);
        }

        // 5、保存sku基本信息
        List<Skus> skus = spuSaveVO.getSkus();
        if (!skus.isEmpty()) {
            skus.forEach((sku) -> {
                SkuInfoEntity skuInfoEntity = new SkuInfoEntity();
                skuInfoEntity.setSpuId(spuBaseInfoEntity.getId());
                skuInfoEntity.setPrice(sku.getPrice());
                skuInfoEntity.setSkuName(sku.getSkuName());
                skuInfoEntity.setSkuSubtitle(sku.getSkuSubtitle());
                skuInfoEntity.setSkuTitle(sku.getSkuTitle());
                skuInfoEntity.setCatalogId(spuSaveVO.getCatalogId());
                skuInfoEntity.setBrandId(spuSaveVO.getBrandId());
                skuInfoEntity.setSaleCount(0L);
                String defaultImg = "default.jpg";
                List<Images> imagesList = sku.getImages();
                if (imagesList != null && !imagesList.isEmpty()) {
                    for (Images image : imagesList) {
                        if (image.getDefaultImg() == 1) {
                            // 该图片是默认图片
                            defaultImg = image.getImgUrl();
                        }
                    }
                }
                skuInfoEntity.setSkuDefaultImg(defaultImg);
                skuInfoService.save(skuInfoEntity);

                // 6、保存sku图片信息
                if (imagesList != null && !imagesList.isEmpty()) {
                    List<SkuImagesEntity> skuImagesEntities = imagesList.stream().map((img) -> {
                        SkuImagesEntity skuImagesEntity = new SkuImagesEntity();
                        skuImagesEntity.setSkuId(skuInfoEntity.getSkuId());
                        skuImagesEntity.setImgSort(0);
                        skuImagesEntity.setImgUrl(img.getImgUrl());
                        skuImagesEntity.setDefaultImg(img.getDefaultImg());
                        return skuImagesEntity;
                    }).filter((entity) -> {
                        return StringUtils.isNotBlank(entity.getImgUrl());
                    }).collect(Collectors.toList());
                    skuImagesService.saveBatch(skuImagesEntities);
                }

                // 7、保存销售属性
                List<Attr> attrs = sku.getAttr();
                if (!attrs.isEmpty()) {
                    List<SkuSaleAttrValueEntity> skuSaleAttrValueEntities = attrs.stream().map((attr -> {
                        SkuSaleAttrValueEntity skuSaleAttrValueEntity = new SkuSaleAttrValueEntity();
                        skuSaleAttrValueEntity.setSkuId(skuInfoEntity.getSkuId());
                        skuSaleAttrValueEntity.setAttrId(attr.getAttrId());
                        skuSaleAttrValueEntity.setAttrName(attr.getAttrName());
                        skuSaleAttrValueEntity.setAttrSort(0);
                        skuSaleAttrValueEntity.setAttrValue(attr.getAttrValue());
                        return skuSaleAttrValueEntity;
                    })).collect(Collectors.toList());
                    skuSaleAttrValueService.saveBatch(skuSaleAttrValueEntities);
                }
            });
        }
    }

    @Override
    public PageUtils queryPageByCondition(Map<String, Object> params) {
        QueryWrapper<SpuInfoEntity> queryWrapper = new QueryWrapper<>();
        // 拿到搜索框输入的检索值
        String key = (String) params.get("key");
        if (StringUtils.isNotBlank(key)) {
            queryWrapper.and((wrapper) -> {
                wrapper.eq("id", key).or().like("spu_name", key);
            });
        }
        // 拿到分类id和品牌id
        String brandId = (String) params.get("brandId");
        String catelogId = (String) params.get("catelogId");
        if (brandId != null && !"0".equalsIgnoreCase(brandId)) {
            queryWrapper.eq("brand_id", brandId);
        }
        if (catelogId != null && !"0".equalsIgnoreCase(catelogId)) {
            queryWrapper.eq("catalog_id", catelogId);
        }
        // 拿到状态值
        String status = (String) params.get("status");
        if (StringUtils.isNotBlank(status)) {
            queryWrapper.eq("publish_status", status);
        }
        IPage<SpuInfoEntity> page = this.page(
                new Query<SpuInfoEntity>().getPage(params),
                queryWrapper
        );
        return new PageUtils(page);
    }

    @Override
    public void up(Long spuId) {
        spuInfoDao.up(spuId);
    }

    @Override
    public void down(Long spuId) {
        spuInfoDao.down(spuId);
    }

}