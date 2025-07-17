package com.bjkj.hospital.pojo.result;

import lombok.Data;

@Data
public class R {
    private  int code;
    private  String message;
    private  Object data;
    public static R ok(Object data){
        R r = new R();
        r.setCode(200);
        r.setData(data);
        return r;
    }
}
