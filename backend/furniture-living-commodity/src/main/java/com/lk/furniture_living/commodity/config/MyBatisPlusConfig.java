package com.lk.furniture_living.commodity.config;

import com.baomidou.mybatisplus.extension.plugins.PaginationInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/22 22:05
 */
@MapperScan(value = "com.lk.furniture_living.commodity.dao")
@EnableTransactionManagement
@Configuration
public class MyBatisPlusConfig {
    @Bean
    public PaginationInterceptor paginationInterceptor() {
        PaginationInterceptor paginationInterceptor = new PaginationInterceptor();
        // 分页数超过规定值后回到第一页
        paginationInterceptor.setOverflow(true);
        // 设置每页最大100条数据
        paginationInterceptor.setLimit(100);
        return paginationInterceptor;
    }
}
