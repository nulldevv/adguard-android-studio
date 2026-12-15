package androidx.lifecycle;

import androidx.lifecycle.Lifecycle$Event;

@java.lang.Deprecated
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.METHOD})
public @interface OnLifecycleEvent {
    Lifecycle$Event value();
}
