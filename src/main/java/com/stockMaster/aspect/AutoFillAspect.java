package com.stockMaster.aspect;

import com.stockMaster.annotation.AutoFill;
import com.stockMaster.common.BaseContext;
import com.stockMaster.enumeration.OperationType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * 自定义切面类，实现公共字段自动填充处理逻辑
 * */

@Aspect
@Component
@Slf4j
public class AutoFillAspect {

    // 拦截mapper下的任意带有AutoFill注解的方法
    @Pointcut("execution(* com.stockMaster.mapper.*.*(..)) && @annotation(com.stockMaster.annotation.AutoFill)")
    public void autoFillPointCut(){}

    @Before("autoFillPointCut()")
    public void autoFill(JoinPoint joinPoint) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        log.info("开始进行公共字段自动填充...");

        // 获取当前被拦截的方法上的数据库操作类型
        MethodSignature signature = (MethodSignature)joinPoint.getSignature();
        AutoFill autoFill = signature.getMethod().getAnnotation(AutoFill.class);
        OperationType type = autoFill.value();
        // 获取entity
        Object[] args = joinPoint.getArgs();
        if(args==null || args.length==0){
            return;
        }
        Object entity = args[0];
        // 准备赋值的数据
        LocalDateTime now = LocalDateTime.now();
        Long currentId = BaseContext.getCurrentId();
        // 根据操作类型来赋值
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