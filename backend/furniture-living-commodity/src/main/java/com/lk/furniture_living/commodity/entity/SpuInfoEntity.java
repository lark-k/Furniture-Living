package com.lk.furniture_living.commodity.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 商品 spu 信息
 * 
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-29 11:18:12
 */
@Data
@TableName("commodity_spu_info")
public class SpuInfoEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 商品 id
	 */
	@TableId
	private Long id;
	/**
	 * 商品名称
	 */
	private String spuName;
	/**
	 * 商品描述
	 */
	private String spuDescription;
	/**
	 * 所属分类id
	 */
	private Long catalogId;
	/**
	 * 品牌 id
	 */
	private Long brandId;
	/**
	 * 商品重量
	 */
	private BigDecimal weight;
	/**
	 * 上架状态[0- 新建，1- 上架，2-下架]
	 */
	private Integer publishStatus;
	/**
	 * 商品创建时间
	 */
	private Date createTime;
	/**
	 * 商品更新时间
	 */
	private Date updateTime;

}
