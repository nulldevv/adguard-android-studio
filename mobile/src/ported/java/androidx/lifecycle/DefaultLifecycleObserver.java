package androidx.lifecycle;

/** DefaultLifecycleObserver.kt */
public interface DefaultLifecycleObserver extends androidx.lifecycle.LifecycleObserver {
    default void onCreate(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
    }

    default void onDestroy(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
    }

    default void onPause(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
    }

    default void onResume(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
    }

    default void onStart(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
    }

    default void onStop(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
    }
}
