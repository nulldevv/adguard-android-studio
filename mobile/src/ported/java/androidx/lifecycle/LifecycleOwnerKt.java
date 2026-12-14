package androidx.lifecycle;

/** LifecycleOwner.kt */
public final class LifecycleOwnerKt {
    private LifecycleOwnerKt() {}

    public static final androidx.lifecycle.LifecycleCoroutineScope getLifecycleScope(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        kotlin.jvm.internal.p.g((Object) lifecycleOwner, "<this>");
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        return androidx.lifecycle.LifecycleKt.getCoroutineScope(lifecycle);
    }
}
