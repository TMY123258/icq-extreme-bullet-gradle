package com.google.errorprone.annotations.concurrent;

public @interface LazyInit {
    String[] value() default {};
}
