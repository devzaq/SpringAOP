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