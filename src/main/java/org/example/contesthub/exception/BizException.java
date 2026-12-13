package org.example.contesthub.exception;


import lombok.Getter;
import org.example.contesthub.common.ErrorCode;

@Getter
public class BizException extends RuntimeException
{
    private final Integer code;
    //默认的
    public BizException(Integer code, String message)
    {
        super(message);
        this.code = code;
    }

    //传递错误码
    //错误码加信息
    public BizException(ErrorCode errorCode,String message)
    {
        super(message);
        this.code = errorCode.getCode();
    }

    //错误码，信息用默认
    public BizException(ErrorCode errorCode)
    {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }
}
