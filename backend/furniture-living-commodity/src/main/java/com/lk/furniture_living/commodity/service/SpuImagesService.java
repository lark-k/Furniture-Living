package com.lk.furniture_living.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lk.common.utils.PageUtils;
import com.lk.furniture_living.commodity.entity.SpuImagesEntity;

import java.util.Map;

/**
 * spu 图片集
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-29 20:58:08
 */
public interface SpuImagesService extends IService<SpuImagesEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

