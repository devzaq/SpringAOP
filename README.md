# What is AOP (Aspect Oriented Programming)

### 1. A layered approach is typically used to build application 

* **Web layer** 
* **Business Layer**
* **Data Layer**

### 2. Each layer has different responsibilities 
* However, there are a few common aspects that apply to all layers
  * Security
  * Performance 
  * Logging 

* These aspects are called cross-cutting concerns 
* **Aspect Oriented Programming** can be used to implement cross-cutting concerns

### `To prevent a lot of duplication of code and maintenance we use AOP`

## Implementation of AOP
1. Implement cross-cutting concerns as an aspect
2. Define point cuts to indicate where the aspects should be applied 

## Frameworks 
1. **Spring AOP** 
   * Not a complete AOP solution but very popular
   * Only works with spring beans
   * Intercept methods call to spring beans
2. **AspectJ** 
   * Complete AOP sol but rarely used
   * Intercept any method calls on any java class
   * _ex: Intercept changes of values in a field_

## Important Terminologies

### Compile Time
* **Advice** - What code to execute 
  * Logging, Auth
* **PointCut** - Expression that identifies method calls to be intercepted
  * `execution(* PACKAGE.*.*(..))`
  * `@Before("execution(* com.dz.spring.learn_spring_aop.aopexample.data.*.*(..))")`
* **Aspect** - A combination of 
  1. _Advice_ - What to do 
  2. _Pointcut_ - When to intercept method calls
```java
@Configuration
@Aspect
public class LoggingAspect {
  private Logger logger = LoggerFactory.getLogger(getClass());
  @Before("execution(* com.dz.spring.learn_spring_aop.aopexample.data.*.*(..))") // When
  public void logMethodCall(JoinPoint joinPoint){
      logger.info("Hi Method Called Pointcut {}", joinPoint); //What
  }
}
```
* **Weaver** - Framework that implements AOP
  * AspectJ or SpringAOP
* **Runtime** - _Join Point_ - When pointcut condition is true advice is executed a specific execution of an advice is called a Join point
```java
public void logMethodCall(JoinPoint joinPoint){
   logger.info("Before Aspect: {} is called with Args: {}", joinPoint, joinPoint.getArgs()); //What
}
```

## Key Annotations

- **@Before**
    - Do something before a method is called.

- **@After**
    - Do something after a method is executed irrespective of:
        - Method executes successfully OR
        - Method throws an exception

- **@AfterReturning**
    - Do something ONLY when a method executes successfully.

- **@AfterThrowing**
    - Do something ONLY when a method throws an exception.
    - ```java
      @AfterThrowing(
      pointcut = "execution(* com.dz.spring.learn_spring_aop.aopexample.*.*.*(..))",
      throwing = "exception"
      )
      public void logMethodCallAfterThrowing(JoinPoint joinPoint, Exception exception){
        logger.info("AfterThrowing Aspect: {} has throw an exception {}", joinPoint, String.valueOf(exception)); //What
      }
      ```
- **@Around**
    - Do something before and after a method execution.
    - Enables behavior that wraps AROUND a method execution.
