package androidx.lifecycle;

/** PausingDispatcher.kt */
public final class PausingDispatcherKt {
    private PausingDispatcherKt() {}

    public static final Object whenCreated(androidx.lifecycle.Lifecycle lifecycle, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle$State state = androidx.lifecycle.Lifecycle$State.CREATED;
        return androidx.lifecycle.PausingDispatcherKt.whenStateAtLeast(lifecycle, state, function2, item);
    }

    public static final Object whenCreated(androidx.lifecycle.LifecycleOwner lifecycleOwner, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        return androidx.lifecycle.PausingDispatcherKt.whenCreated(lifecycle, function2, item);
    }

    public static final Object whenResumed(androidx.lifecycle.Lifecycle lifecycle, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle$State state = androidx.lifecycle.Lifecycle$State.RESUMED;
        return androidx.lifecycle.PausingDispatcherKt.whenStateAtLeast(lifecycle, state, function2, item);
    }

    public static final Object whenResumed(androidx.lifecycle.LifecycleOwner lifecycleOwner, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        return androidx.lifecycle.PausingDispatcherKt.whenResumed(lifecycle, function2, item);
    }

    public static final Object whenStarted(androidx.lifecycle.Lifecycle lifecycle, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle$State state = androidx.lifecycle.Lifecycle$State.STARTED;
        return androidx.lifecycle.PausingDispatcherKt.whenStateAtLeast(lifecycle, state, function2, item);
    }

    public static final Object whenStarted(androidx.lifecycle.LifecycleOwner lifecycleOwner, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        return androidx.lifecycle.PausingDispatcherKt.whenStarted(lifecycle, function2, item);
    }

    public static final Object whenStateAtLeast(androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.Lifecycle$State state, kotlin.jvm.functions.Function2 function2, r6.d item) {
        X7.x0 item2 = X7.T.c();
        X7.x0 item3 = item2.N();
        androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2 item4 = new androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2(lifecycle, state, function2, (r6.d) null);
        return X7.g.e((r6.g) item3, (kotlin.jvm.functions.Function2) item4, item);
    }
}
