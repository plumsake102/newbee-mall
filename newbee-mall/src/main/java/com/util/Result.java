package com.util;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
public class Result <T> implements Serializable {
    private static final long serialVersionUID = 1L;
    //业务码
    @Schema(description = "返回码")
    private int resultCode;
    @Schema(description = "返回信息")
    private String message;
    @Schema(description = "返回数据")
    private T data;

    public Result(){}
    public Result(int resultCode, String message) {
        this.resultCode = resultCode;
        this.message = message;
    }
    public int getResultCode() {
        return resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Result{" +
                "resultCode=" + resultCode +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }

}
