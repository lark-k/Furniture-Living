package com.lk.common.valid;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/22 16:33
 * 自定义校验器
 * <CustomValidatedAnnotation, Integer> 指定对哪个自定义校验注解生效，指定对什么类型的数据生效
 */
public class CustomValidator implements ConstraintValidator<CustomValidatedAnnotation, Integer> {
    String regexp = "";

    @Override
    public void initialize(CustomValidatedAnnotation constraintAnnotation) {
        // 拿到注解中填入的正则表达式
        regexp = constraintAnnotation.regexp();
    }

    /**
     * @param value                      被自定义注解所修饰的属性的值
     * @param constraintValidatorContext
     * @return
     */
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) {
            return false;
        }
        return value.toString().matches(regexp);
    }
}
