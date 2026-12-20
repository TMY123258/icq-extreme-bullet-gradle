package org.checkerframework.checker.nullness.qual;

public @interface RequiresNonNull {
    String[] value() default {};
}
