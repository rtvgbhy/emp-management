package com.zym.emp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {
    private String msg;
    private String code;
    private Object data;

    public static Result success(Object data) {
        return new Result("操作成功", "200", data);
    }
    public static Result error(String msg) {
        return new Result(msg, "500", null);
    }
}
