package com.lk.furniture_living.commodity.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * 商品分类表
 * 
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-16 16:30:10
 */
@Data
@TableName("commodity_category")
public class CategoryEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId
	private Long id;
	/**
	 * 名称
	 */
	private String name;
	/**
	 * 父分类 id
	 */
	private Long parentId;
	/**
	 * 层级
	 */
	private Integer catLevel;
	/**
	 * 0 不显示，1 显示
	 * TableLogic注解用于配置逻辑删除，1表示不删除，0表示删除
	 * 所谓逻辑删除就是通过设置某个字段的值使该字段隐藏，并不是真正的删除
	 */
	@TableLogic(value = "1",delval = "0")
	private Integer isShow;
	/**
	 * 排序
	 */
	private Integer sort;
	/**
	 * 图标
	 */
	private String icon;
	/**
	 * 统计单位
	 */
	private String proUnit;
	/**
	 * 商品数量
	 */
	private Integer proCount;

	/**
	 * 该字段用于展示子分类，通过注解指定该字段并不在数据库表中
	 * JsonInclude(value = JsonInclude.Include.NON_EMPTY) 表示如果childrenCategories为空就不返回
	 */
	@TableField(exist = false)
	@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
	private List<CategoryEntity> childrenCategories;

}
