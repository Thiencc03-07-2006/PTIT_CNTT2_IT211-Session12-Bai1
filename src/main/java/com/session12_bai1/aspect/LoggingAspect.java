package com.session12_bai1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // Buoc 1: @Before - log ten method va tham so dau vao cua Controller
    @Before("execution(* com.session12_bai1.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("[BEFORE] Goi method: " + methodName + " | Tham so: " + Arrays.toString(args));
    }

    // Buoc 2: @AfterReturning - log ten method va ket qua tra ve cua Service
    @AfterReturning(
            pointcut = "execution(* com.session12_bai1.service.*.*(..))",
            returning = "result"
    )
    public void logAfterService(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[AFTER_RETURNING] Service method: " + methodName + " | Ket qua: " + result);
    }

    // Buoc 3: @Around - do thoi gian thuc thi cua Controller
    @Around("execution(* com.session12_bai1.controller.*.*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        System.out.println("[AROUND] Method: " + methodName + " | Thoi gian thuc thi: " + (endTime - startTime) + " ms");

        return result;
    }
}
