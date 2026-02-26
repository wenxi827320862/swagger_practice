package com.wenxi.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Target 指定注解作用范围，可以定义在什么资源上
 *  Element.METHOD：方法上
 *  Element.TYPE：类型上
 *  Element.FIELD：属性上
 *  Element.PARAMETER：参数上
 * @Retention ：指定注解的保留策略，在什么时候可以生效
 *  RetentionPolicy.SOURCE：源码中
 *  RetentionPolicy.CLASS：字节码中
 *  RetentionPolicy.RUNTIME：运行时
 */
@Target(value = {ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface MyAnnotation4Swagger {

    // 自定义注解中的属性，相当于@MyAnnotation4Swagger(value="")
    String value() default "";
}
