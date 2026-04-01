package com.lk.furniture_living.commodity.entity.vo;

import com.lk.furniture_living.commodity.entity.SkuInfoEntity;
import lombok.Data;

import java.util.List;

/**
 * {@code @Author} 梁科
 * {@code @Version} 1.0
 *
 * @ Date 2026/4/1 21:41
 */
@Data
public class SearchResultVO {
    // sku信息
    private List<SkuInfoEntity> commodity;
    // 当前页
    private Long pageNum;
    // 总的记录数
    private Long total;
    // 总页数
    private Long totalPages;
    // 分页导航条
    private List<Integer> pageNavs;
}
