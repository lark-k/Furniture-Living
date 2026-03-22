package com.lk.common.exception;

/**
 * {@code @Author} 梁科
 * {@code @Version} 1.0
 * @ Date 2026/3/22 14:26
 * 统一异常状态码以及异常信息
 */
public enum ExceptionStatusCode {
    /**
     * 前端表单参数校验异常的枚举常量
     */
    VALID_EXCEPTION(40000,"参数校验异常"),
    UNKnow_EXCEPTION(40001,"系统未知异常");
    private Integer code;
    private String msg;

    ExceptionStatusCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
