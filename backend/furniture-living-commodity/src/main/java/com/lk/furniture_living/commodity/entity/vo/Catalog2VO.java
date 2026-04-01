package com.lk.furniture_living.commodity.entity.vo;

import lombok.Data;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/4/1 11:01
 */
@Data
public class Catalog2VO {
    /**
     * 1级分类的id
     */
    private Long catalog1Id;
    /**
     * 2级分类对应的所有3级分类
     */
    private List<catalog3VO>  catalog3List;
    /**
     * 2级分类自身id
     */
    private Long id;
    /**
     * 2级分类自身name
     */
    private String name;


    @Data
    public static class catalog3VO {
        /**
         * 2级分类的id
         */
        private Long catalog2Id;
        /**
         * 3级分类本身的id
         */
        private Long id;
        /**
         * 3级分类本身的name
         */
        private String name;
    }
}
