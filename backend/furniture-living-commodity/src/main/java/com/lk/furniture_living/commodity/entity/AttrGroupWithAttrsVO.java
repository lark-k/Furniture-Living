package com.lk.furniture_living.commodity.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/28 13:53
 */
@Data
public class AttrGroupWithAttrsVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;
    /**
     * 组名
     */
    private String name;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 说明
     */
    private String description;
    /**
     * 组图标
     */
    private String icon;
    /**
     * 所属分类id
     */
    private Long categoryId;

    /**
     * 该属性组所关联的基本属性
     */
    private List<AttrEntity> attrs;
}
