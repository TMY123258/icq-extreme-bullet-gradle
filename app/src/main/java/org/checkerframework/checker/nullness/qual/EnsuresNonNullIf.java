package org.checkerframework.checker.nullness.qual;

public @interface EnsuresNonNullIf {
    String[] expression() default {};
    boolean result() default false;
}
