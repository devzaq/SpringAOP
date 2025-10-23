package com.dz.spring.learn_spring_aop.aopexample.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
@Aspect
public class PerformanceTrackingAspect {
    Logger logger = LoggerFactory.getLogger(getClass());
//    @Around("CommonPointcutConfig.businessAndDataPackageConfig()")
    @Around("CommonPointcutConfig.trackTimeAnnotation()")
    public Object findExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        //Start timer
        long startTime = System.currentTimeMillis();

        //execute method
        Object returnValue = proceedingJoinPoint.proceed();

        //End timer
        long endTime = System.currentTimeMillis();

        long duration = endTime - startTime;

        logger.info("Around Performance Aspect - {} Total Execution time: {}", proceedingJoinPoint, duration);

        return returnValue;


    }
}
