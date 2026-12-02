package com.example.studentmanagement.config;

import com.example.studentmanagement.entity.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 * 
 * 统一处理Controller层抛出的异常
 * 避免异常信息直接暴露给前端
 * 
 * @RestControllerAdvice: Spring的全局异常处理注解
 *   - 是@ControllerAdvice和@ResponseBody的组合注解
 *   - 用于捕获Controller层抛出的异常
 *   - 返回值会自动转为JSON格式
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理IllegalArgumentException异常
     * 
     * @ExceptionHandler: 异常处理注解
     *   - 指定要处理的异常类型
     *   - 当Controller抛出该类型异常时，会调用此方法处理
     * 
     * @param e 异常对象
     * @return 统一的错误响应
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<String> handleIllegalArgumentException(IllegalArgumentException e) {
        // 返回参数校验失败的错误信息
        return Result.error(400, e.getMessage());
    }

    /**
     * 处理所有未捕获的异常
     * 
     * Exception是所有异常的父类，可以捕获所有异常
     * 建议放在最后，作为兜底处理
     * 
     * @param e 异常对象
     * @return 统一的错误响应
     */
    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        // 打印异常堆栈信息（开发环境使用）
        e.printStackTrace();
        // 返回通用的错误信息（生产环境不应暴露具体异常信息）
        return Result.error("系统异常，请联系管理员");
    }
}
