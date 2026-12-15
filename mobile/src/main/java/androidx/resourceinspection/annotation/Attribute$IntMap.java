package androidx.resourceinspection.annotation;

/** Attribute.java */
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.SOURCE)
@java.lang.annotation.Target(value = {})
public @interface Attribute$IntMap {
    int mask() default 0;

    String name();

    int value();
}
