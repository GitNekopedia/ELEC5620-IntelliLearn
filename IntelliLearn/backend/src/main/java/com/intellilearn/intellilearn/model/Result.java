package com.intellilearn.intellilearn.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.poi.ss.formula.functions.T;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {

    private Integer code; // 业务状态码 0-成功 1-失败
    private String message; // 提示信息
    private T data; // 响应数据

    // 快速返回操作成功响应结果(带响应数据)
    public static <E> Result<E> success(E data) {
        return new Result<>(0, "Successfully!", data);
    }

    // 快速返回操作成功响应结果
    public static Result success() {
        return new Result<>(0, "Successfully!", null);
    }

    // 快速返回操作失败响应结果
    public static Result error(String message) {
        return new Result<>(1, message, null);
    }
}
