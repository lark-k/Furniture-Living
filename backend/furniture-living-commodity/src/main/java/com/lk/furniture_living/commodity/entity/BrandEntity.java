package com.lk.furniture_living.commodity.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

import lombok.Data;
import org.hibernate.validator.constraints.URL;

import javax.validation.constraints.*;

/**
 * 家居品牌
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-19 17:19:44
 */
@Data
@TableName("commodity_brand")
public class BrandEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 品牌名
     */
    @NotBlank(message = "品牌名不能为空")
    private String name;
    /**
     * logo
     */
    @NotBlank(message = "logo不能为空")
    @URL(message = "logo必须为合法的url")
    private String logo;
    /**
     * 说明
     */
    private String description;
    /**
     * 显示
     * 后面设置自定义校验器！！！
     */
    @NotNull(message = "是否显示不能为空")
    @Min(value = 0, message = "是否显示值必须是0或1")
    @Max(value = 1, message = "是否显示值必须是0或1")
    @Digits(integer = 1, fraction = 0, message = "是否显示值必须是0或1")
    private Integer isshow;
    /**
     * 检索首字母
     */
    @NotNull(message = "检索首字母不能为空")
    @Pattern(regexp = "^[a-zA-Z]$", message = "检索首字母必须为英文字母")
    private String firstLetter;
    /**
     * 排序
     */
    @NotNull(message = "排序值不能为空")
    @Min(value = 0, message = "排序值必须≥0")
    private Integer sort;

}
