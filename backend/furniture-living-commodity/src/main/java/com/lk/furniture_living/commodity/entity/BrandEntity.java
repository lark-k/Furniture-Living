package com.lk.furniture_living.commodity.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

import com.lk.common.valid.CustomValidatedAnnotation;
import com.lk.common.valid.SaveGroup;
import com.lk.common.valid.UpdateGroup;
import com.lk.common.valid.UpdateIsshowGroup;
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
    @NotNull(message = "修改时id不能为空", groups = {UpdateGroup.class, UpdateIsshowGroup.class})
    @Null(message = "增加时id必须为空", groups = {SaveGroup.class})
    private Long id;
    /**
     * 品牌名
     */
    @NotBlank(message = "品牌名不能为空", groups = {SaveGroup.class, UpdateGroup.class})
    private String name;
    /**
     * logo
     */
    @NotBlank(message = "logo不能为空", groups = {SaveGroup.class, UpdateGroup.class})
    @URL(message = "logo必须为合法的url", groups = {SaveGroup.class, UpdateGroup.class})
    private String logo;
    /**
     * 说明
     */
    private String description;
    /**
     * 显示
     * 后面设置自定义校验器！！！
     */
    @NotNull(message = "是否显示不能为空",groups = {SaveGroup.class, UpdateGroup.class, UpdateIsshowGroup.class})
//    @Min(value = 0, message = "是否显示值必须是0或1",groups = {SaveGroup.class, UpdateGroup.class})
//    @Max(value = 1, message = "是否显示值必须是0或1",groups = {SaveGroup.class, UpdateGroup.class})
//    @Digits(integer = 1, fraction = 0, message = "是否显示值必须是0或1",groups = {SaveGroup.class, UpdateGroup.class})
    @CustomValidatedAnnotation(groups = {SaveGroup.class, UpdateGroup.class, UpdateIsshowGroup.class}, message = "是否显示值必须满足0或1", regexp = "^[0-1]$")
    private Integer isshow;
    /**
     * 检索首字母
     */
    @NotNull(message = "检索首字母不能为空", groups = {SaveGroup.class, UpdateGroup.class})
    @Pattern(regexp = "^[a-zA-Z]$", message = "检索首字母必须为英文字母", groups = {SaveGroup.class, UpdateGroup.class})
    private String firstLetter;
    /**
     * 排序
     */
    @NotNull(message = "排序值不能为空", groups = {SaveGroup.class, UpdateGroup.class})
    @Min(value = 0, message = "排序值必须≥0", groups = {SaveGroup.class, UpdateGroup.class})
    private Integer sort;

}
