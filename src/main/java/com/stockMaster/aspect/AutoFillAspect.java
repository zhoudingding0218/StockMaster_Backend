package com.stockMaster.aspect;

import com.stockMaster.annotation.AutoFill;
import com.stockMaster.common.BaseContext;
import com.stockMaster.enumeration.OperationType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * Implement specific logic for automatic filling of common fields
 * */

@Aspect
@Component
@Slf4j
public class AutoFillAspect {

    // Intercept any method with AutoFill annotation under the mapper
    @Pointcut("execution(* com.stockMaster.mapper.*.*(..)) && @annotation(com.stockMaster.annotation.AutoFill)")
    public void autoFillPointCut(){}

    @Before("autoFillPointCut()")
    public void autoFill(JoinPoint joinPoint) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        log.info("Start automatic filling of public fields...");

        // Retrieve the database operation type on the currently intercepted method
        MethodSignature signature = (MethodSignature)joinPoint.getSignature();
        AutoFill autoFill = signature.getMethod().getAnnotation(AutoFill.class);
        OperationType type = autoFill.value();
        // Get entity
        Object[] args = joinPoint.getArgs();
        if(args==null || args.length==0){
            return;
        }
        Object entity = args[0];
        // Prepare data for assignment
        LocalDateTime now = LocalDateTime.now();
        Long currentId = BaseContext.getCurrentId();
        // Assign values based on the type of operation
        if(type==OperationType.INSERT){
            Method setCreateTime= entity.getClass().getDeclaredMethod("setCreateTime",LocalDateTime.class);
            Method setCreateUser= entity.getClass().getDeclaredMethod("setCreateUser",Long.class);
            Method setUpdateTime= entity.getClass().getDeclaredMethod("setUpdateTime",LocalDateTime.class);
            Method setUpdateUser= entity.getClass().getDeclaredMethod("setUpdateUser",Long.class);

            setCreateTime.invoke(entity,now);
            setCreateUser.invoke(entity,currentId);
            setUpdateTime.invoke(entity,now);
            setUpdateUser.invoke(entity,currentId);
        }else if(type==OperationType.UPDATE){
            Method setUpdateTime= entity.getClass().getDeclaredMethod("setUpdateTime",LocalDateTime.class);
            Method setUpdateUser= entity.getClass().getDeclaredMethod("setUpdateUser",Long.class);

            setUpdateTime.invoke(entity,now);
            setUpdateUser.invoke(entity,currentId);
        }
    }
}