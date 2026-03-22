package com.lk.furniture_living.commodity.service.impl;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.AttrgroupDao;
import com.lk.furniture_living.commodity.entity.AttrgroupEntity;
import com.lk.furniture_living.commodity.service.AttrgroupService;


@Service("attrgroupService")
public class AttrgroupServiceImpl extends ServiceImpl<AttrgroupDao, AttrgroupEntity> implements AttrgroupService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<AttrgroupEntity> page = this.page(
                new Query<AttrgroupEntity>().getPage(params),
                new QueryWrapper<AttrgroupEntity>()
        );

        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Long categoryId) {
        QueryWrapper<AttrgroupEntity> wrapper = new QueryWrapper<>();
        // key为前端搜索框中输入的数据
        String key = (String) params.get("key");
        if (StringUtils.isNotBlank(key)) {
            // 输入框输入的数据不为空
            wrapper.and((item) -> {
                item.eq("id", key).or().like("name", key);
            });
        }
        if (categoryId != 0) {
            wrapper.eq("category_id", categoryId);
        }
        IPage<AttrgroupEntity> page = this.page(
                new Query<AttrgroupEntity>().getPage(params),
                wrapper
        );
        return new PageUtils(page);
    }

}