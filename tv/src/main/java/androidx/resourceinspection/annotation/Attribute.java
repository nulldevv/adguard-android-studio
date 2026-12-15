package androidx.resourceinspection.annotation;

@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.SOURCE)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.METHOD})
public @interface Attribute {
    Attribute$IntMap[] intMapping() default {};

    String value();
}
