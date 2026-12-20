package com.google.errorprone.annotations;

public @interface DoNotMock {
    String[] value() default {};
}
