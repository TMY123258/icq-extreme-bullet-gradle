package android.support.annotation;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface RestrictTo {
    Scope[] value() default {};
    enum Scope {LIBRARY_GROUP, LIBRARY}
}
