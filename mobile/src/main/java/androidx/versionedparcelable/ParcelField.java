package androidx.versionedparcelable;

@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.SOURCE)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.FIELD})
public @interface ParcelField {
    String defaultValue() default "";

    int value();
}
