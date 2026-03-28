package com.lk.furniture_living.commodity.service.impl;

import com.lk.furniture_living.commodity.dao.AttrAttrgroupRelationDao;
import com.lk.furniture_living.commodity.dao.AttrDao;
import com.lk.furniture_living.commodity.entity.AttrAttrgroupRelationEntity;
import com.lk.furniture_living.commodity.entity.AttrEntity;
import com.lk.furniture_living.commodity.entity.AttrGroupWithAttrsVO;
import com.lk.furniture_living.commodity.service.AttrService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.Query;

import com.lk.furniture_living.commodity.dao.AttrgroupDao;
import com.lk.furniture_living.commodity.entity.AttrgroupEntity;
import com.lk.furniture_living.commodity.service.AttrgroupService;

import javax.annotation.Resource;


@Service("attrgroupService")
public class AttrgroupServiceImpl extends ServiceImpl<AttrgroupDao, AttrgroupEntity> implements AttrgroupService {

    @Resource
    private AttrAttrgroupRelationDao attrAttrgroupRelationDao;
    @Resource
    private AttrDao attrDao;
    @Resource
    private AttrService attrService;
    @Autowired
    private AttrgroupDao attrgroupDao;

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

    @Override
    public List<AttrEntity> getGroupRelationAttr(Long attrGroupId) {
        // 根据属性组id查询属性组与属性关联表中的所有属性id
        List<AttrAttrgroupRelationEntity> relationEntities = attrAttrgroupRelationDao.selectList(new QueryWrapper<AttrAttrgroupRelationEntity>().eq("attr_group_id", attrGroupId));
        List<Long> attrIds = relationEntities.stream().map(AttrAttrgroupRelationEntity::getAttrId).collect(Collectors.toList());
        // 根据属性id查找所有的属性实体，然后返回给前端
        if (attrIds.isEmpty()) {
            return null;
        }
        return attrDao.selectList(new QueryWrapper<AttrEntity>().in("attr_id", attrIds));
    }

    @Override
    public void batchDeleteRelation(AttrAttrgroupRelationEntity[] attrAttrgroupRelationEntities) {
        attrAttrgroupRelationDao.batchDelete(Arrays.asList(attrAttrgroupRelationEntities));
    }

    @Override
    public PageUtils showAllowRelation(Map<String, Object> params, Long attrGroupId) {
        // 根据属性组id获取对应绑定的分类id
        AttrgroupEntity attrgroupEntity = getById(attrGroupId);
        Long categoryId = attrgroupEntity.getCategoryId();
        // 设置查询条件
        QueryWrapper<AttrEntity> queryWrapper = new QueryWrapper<AttrEntity>();
        // 查询该属性组绑定的对应分类以及基本属性
        queryWrapper.eq("category_id", categoryId).eq("attr_type", 1);

        //根据category_id获取所有的attr_group_id
        List<AttrgroupEntity> group = attrgroupDao.selectList(new QueryWrapper<AttrgroupEntity>().eq("category_id", categoryId));
        List<Long> attrGroupIds = group.stream().map(AttrgroupEntity::getId).collect(Collectors.toList());
        List<AttrAttrgroupRelationEntity> relationEntities = attrAttrgroupRelationDao.selectList(new QueryWrapper<AttrAttrgroupRelationEntity>().in("attr_group_id", attrGroupIds));
        List<Long> attrIds = relationEntities.stream().map(AttrAttrgroupRelationEntity::getAttrId).collect(Collectors.toList());
        if (!attrIds.isEmpty()) {
            // 排除已经关联了其它属性组的属性
            queryWrapper.notIn("attr_id", attrIds);
        }

        // 得到搜索框输入的关键字
        String key = params.get("key").toString();
        if (StringUtils.isNotBlank(key)) {
            queryWrapper.and((item) -> {
                item.eq("attr_id", key).or().like("attr_name", key);
            });
        }

        IPage<AttrEntity> page = attrService.page(
                new Query<AttrEntity>().getPage(params),
                queryWrapper
        );

        return new PageUtils(page);
    }

    @Override
    public List<AttrGroupWithAttrsVO> getAttrGroupWithAttr(Long categoryId) {

        // 根据分类id获取该分类下的所有属性组
        List<AttrgroupEntity> attrGroupEntities = list(new QueryWrapper<AttrgroupEntity>().eq("category_id", categoryId));
        List<AttrGroupWithAttrsVO> attrGroupWithAttrsVOS = attrGroupEntities.stream().map((item) -> {
            // 遍历所有的属性组对象，然后将属性copy给VO对象，最后收集成集合
            AttrGroupWithAttrsVO attrGroupWithAttrsVO = new AttrGroupWithAttrsVO();
            BeanUtils.copyProperties(item, attrGroupWithAttrsVO);
            // 根据属性组id查询所有的基本属性，并设置给vo对象
            List<AttrEntity> attrs = getGroupRelationAttr(attrGroupWithAttrsVO.getId());
            attrGroupWithAttrsVO.setAttrs(attrs);
            return attrGroupWithAttrsVO;
        }).collect(Collectors.toList());
        return attrGroupWithAttrsVOS;

    }

}