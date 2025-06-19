package com.sky.annotation;

import com.sky.enumeration.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)//注解的作用范围
@Retention(RetentionPolicy.RUNTIME)//注解的生命周期
public @interface AutoFill {
    OperationType value();//指定用户的操作类型：insert update
}
