package org.checkerframework.checker.nullness.qual;

public @interface EnsuresNonNull {
    String[] value() default {};
}
