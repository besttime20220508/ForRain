package com.tist.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 純標記用，給予未管控到的控制器，追加至選單及角色權限管控行列
 *
 * @see com.tist.service.impl.ProgramServiceImpl
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface PermissionControl {
    String value() default "";
}
