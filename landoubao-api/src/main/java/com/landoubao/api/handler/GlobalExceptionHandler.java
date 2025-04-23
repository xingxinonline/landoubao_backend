package com.landoubao.api.handler;

import com.landoubao.api.dto.result.Result;
import com.landoubao.common.exception.BaseCoreException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * @Author: Mr.WenMing Zhang
 * @Date: 2025/04/17 17:08
 * @Description:
 **/
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(value = BaseCoreException.class)
    public Result handler(BaseCoreException baseCoreException) {
        log.warn("接口异常msg{}", baseCoreException);
        return Result.error(baseCoreException.getCode(), baseCoreException.getMsg(), null);
    }

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(value = RuntimeException.class)
    public Result handler(RuntimeException runtimeException) {
        log.error("接口调用异常cause{}", runtimeException);
        return Result.error(runtimeException.getMessage(), null);
    }

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(value = Exception.class)
    public Result handler(Exception exception) {
        log.error("接口调用异常cause{}", exception);
        return Result.error(exception.getMessage(), null);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public Result handleNoResourceFound(NoResourceFoundException ex) {
        return Result.error("No static resource " + ex.getResourcePath());
    }
}
