package com.fatezeus.common.entity;



import lombok.Data;

import java.io.Serializable;
@Data
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    private int code; // 业务状态码
    private String msg; // 提示信息
    private T data; // 返回数据

    // 成功静态方法
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.code = 200;
        result.msg = "Success";
        result.data = data;
        return result;
    }

    // 失败静态方法
    public static <T> Result<T> failure(int code, String msg) {
        Result<T> result = new Result<>();
        result.code = code;
        result.msg = msg;
        return result;
    }

    // 省略 Getter/Setter...
}