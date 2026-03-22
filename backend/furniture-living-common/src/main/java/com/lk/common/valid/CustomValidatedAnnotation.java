package com.lk.common.valid;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/22 16:18
 * 自定义校验注解（参考@NotNull注解的源码进行编写即可）
 * Constraint注解用于指定校验器
 */
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(
        validatedBy = {CustomValidator.class}
)
public @interface CustomValidatedAnnotation {
    String message() default "{javax.validation.constraints.CustomValidatedAnnotation.message}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * 填写正则表达式
     * @return
     */
    String regexp() default "";
}
