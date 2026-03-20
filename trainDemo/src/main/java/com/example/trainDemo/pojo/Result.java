package com.example.trainDemo.pojo;

import lombok.Data;

@Data
public class Result {
    private Integer code;
    private String msg;
    private Object data;

    public static Result success() {
        Result r = new Result();
        r.setCode(1);
        r.setMsg("操作成功");
        return r;
    }

    public static Result success(Object data) {
        Result r = new Result();
        r.setCode(1);
        r.setMsg("操作成功");
        r.setData(data);
        return r;
    }

    public static Result error(String msg) {
        Result r = new Result();
        r.setCode(0);
        r.setMsg(msg);
        return r;
    }
}
