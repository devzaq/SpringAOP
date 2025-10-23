package com.dz.spring.learn_spring_aop.aopexample.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
@Aspect
public class LoggingAspect {
    private Logger logger = LoggerFactory.getLogger(getClass());
//    @Before("execution(* com.dz.spring.learn_spring_aop.aopexample.data.*.*(..))") // When
    @Before("CommonPointcutConfig.businessAndDataPackageConfig()") // When
    public void logMethodCall(JoinPoint joinPoint){
        logger.info("Before Aspect: {} is called with Args: {}", joinPoint, joinPoint.getArgs()); //What
    }

//    @After("execution(* com.dz.spring.learn_spring_aop.aopexample.*.*.*(..))") // When
    @After("CommonPointcutConfig.businessAndDataPackageConfig()") // When
    public void logMethodCallAfterExecution(JoinPoint joinPoint){
        logger.info("After Aspect: {} is Executed", joinPoint); //What
    }

    @AfterThrowing(
//            pointcut = "execution(* com.dz.spring.learn_spring_aop.aopexample.*.*.*(..))",
            pointcut = "CommonPointcutConfig.businessAndDataPackageConfig()",
            throwing = "exception"
    )
    public void logMethodCallAfterThrowing(JoinPoint joinPoint, Exception exception){
        logger.info("AfterThrowing Aspect: {} has throw an exception {}", joinPoint, String.valueOf(exception)); //What
    }

    @AfterReturning(
//            pointcut = "execution(* com.dz.spring.learn_spring_aop.aopexample.*.*.*(..))",
            pointcut = "CommonPointcutConfig.businessAndDataPackageConfig()",
            returning = "value"
    ) // When
    public void logMethodCallAfterReturning(JoinPoint joinPoint, Object value){
        logger.info("AfterReturning Aspect: {} Method Executed successfully with value: {}", joinPoint, value); //What
    }


}
