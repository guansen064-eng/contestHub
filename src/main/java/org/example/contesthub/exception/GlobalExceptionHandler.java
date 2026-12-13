package org.example.contesthub.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.contesthub.common.ErrorCode;
import org.example.contesthub.common.Result;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler
{
    //自定义异常
    @ExceptionHandler(BizException.class)
    public Result<Void> handleBizException(BizException e)
    {
        //这个是写进服务器的
        log.warn("业务异常: code={}, message={}", e.getCode(), e.getMessage());

        //这个是返回给前端的
        return Result.fail(e.getCode(), e.getMessage());
    }

    //参数校验失败异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException e)
    {
        //这个是写进服务器的
        FieldError fieldError = e.getBindingResult().getFieldError();
        String message = (fieldError != null) ? fieldError.getDefaultMessage(): "参数校验失败";
        log.warn("错误信息：{}",message);

        //这个是返回给前端的
        return Result.fail(ErrorCode.BAD_REQUEST,message);
    }

    //兜底异常
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e)
    {
        //这个是发给服务器的
        log.error("发生未知错误",e);

        //这个是返回给前端的
        return Result.fail(ErrorCode.INTERNAL_ERROR);
    }
}
