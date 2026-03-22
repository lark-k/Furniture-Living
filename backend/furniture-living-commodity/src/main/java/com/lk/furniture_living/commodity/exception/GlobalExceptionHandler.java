package com.lk.furniture_living.commodity.exception;

import com.lk.common.exception.ExceptionStatusCode;
import com.lk.common.utils.R;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/21 23:06
 */
@ControllerAdvice
@RestController
public class GlobalExceptionHandler {
    /**
     * 专门处理参数校验异常的全局异常处理器
     *
     * @param e 参数校验失败信息
     * @return
     */
    @ExceptionHandler({MethodArgumentNotValidException.class})
    public R NotValidParamExceptionHandler(MethodArgumentNotValidException e) {
        // 收集参数校验失败时的错误信息
        Map<String, String> map = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach((item) -> {
            String key = item.getField();
            String value = item.getDefaultMessage();
            map.put(key, value);
        });
        return R.error(ExceptionStatusCode.VALID_EXCEPTION.getCode(), ExceptionStatusCode.VALID_EXCEPTION.getMsg()).put("data", map);
    }

    /**
     * 处理其它异常的全局异常处理器
     *
     * @param e 异常信息
     * @return
     */
    @ExceptionHandler({Throwable.class})
    public R otherException(Throwable e) {
        return R.error(ExceptionStatusCode.UNKnow_EXCEPTION.getCode(), ExceptionStatusCode.UNKnow_EXCEPTION.getMsg());
    }
}
