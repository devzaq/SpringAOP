package com.dz.spring.learn_spring_aop.aopexample.aspects;

import org.aspectj.lang.annotation.Pointcut;

public class CommonPointcutConfig {

    @Pointcut("execution(* com.dz.spring.learn_spring_aop.aopexample.*.*.*(..))")
    public void businessAndDataPackageConfig(){}

     @Pointcut("execution(* com.dz.spring.learn_spring_aop.aopexample.buisness.*.*(..))")
    public void businessDataPackageConfig(){}

     @Pointcut("execution(* com.dz.spring.learn_spring_aop.aopexample.data.*.*(..))")
    public void dataPackageConfig(){}

    @Pointcut("bean(*Service*)") // any class(bean) with Service name in it
    public void commonPackageConfigUsingBean(){}

    @Pointcut("@annotation(com.dz.spring.learn_spring_aop.aopexample.annotations.TrackTime)")
    public void trackTimeAnnotation(){}


}
