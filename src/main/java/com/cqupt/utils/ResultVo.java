package com.cqupt.utils;

import lombok.Data;

/**
 * @Author Esther
 * @Date $2025/6/19 $15:08
 * @Version 1.0
 * @注释
 */

@Data
public class ResultVo<T>{
    private boolean flag;
    private String message;
    private T data;

    // 成功添加data
    // 成功添加message
    public static <T> ResultVo<T> ok(String message) {
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setMessage(message);
        resultVo.setFlag(true);
        return resultVo;
    }

    // 成功添加data
    public static <T> ResultVo<T> ok(T data) {
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setData(data);
        resultVo.setFlag(true);
        return resultVo;
    }

    // 成功添加data和message
    public static <T> ResultVo<T> ok(T data, String message) {
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setData(data);
        resultVo.setMessage(message);
        resultVo.setFlag(true);
        return resultVo;
    }

    // 失败添加message
    public static <T> ResultVo<T> fail(String message) {
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setMessage(message);
        resultVo.setFlag(false);
        return resultVo;
    }

    // 失败添加data
    public static <T> ResultVo<T> fail(T data) {
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setData(data);
        resultVo.setFlag(false);
        return resultVo;
    }

    // 失败添加data和message
    public static <T> ResultVo<T> fail(T data, String message) {
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setData(data);
        resultVo.setMessage(message);
        resultVo.setFlag(false);
        return resultVo;
    }

    // 错误处理
    public static <T> ResultVo<T> error(Exception e) {
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setMessage("系统发送异常: " + e.getMessage());
        resultVo.setFlag(false);
        return resultVo;
    }


}
