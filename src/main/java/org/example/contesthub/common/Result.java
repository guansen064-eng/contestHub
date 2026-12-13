package org.example.contesthub.common;

import lombok.Data;

@Data
public class Result<T>
{
    private Integer code;
    private String message;
    private T data;

    public static <T> Result<T> ok(T data)
    {
        Result<T> r = new Result<T>();
        r.setCode(200);
        r.setMessage("ok");
        r.setData(data);

        return r;
    }

    public static <T> Result<T> ok()
    {
        return ok(null);
    }

    public static <T> Result<T> fail(Integer code,String message)
    {
        Result<T> r = new Result<T>();
        r.setCode(code);
        r.setMessage(message);
        r.setData(null);

        return r;
    }

    public static <T> Result<T> fail(ErrorCode errorCode)
    {
       Result<T> r = new Result<T>();
       r.setCode(errorCode.getCode());
       r.setMessage(errorCode.getMessage());
       r.setData(null);

       return r;
    }

    public static <T> Result<T> fail(ErrorCode errorCode,String message)
    {
        Result<T> r = new Result<T>();
        r.setCode(errorCode.getCode());
        r.setMessage(message);
        r.setData(null);

        return r;
    }
}
