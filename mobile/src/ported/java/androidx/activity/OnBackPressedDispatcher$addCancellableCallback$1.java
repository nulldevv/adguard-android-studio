package androidx.activity;

/** OnBackPressedDispatcher.kt */
final class OnBackPressedDispatcher$addCancellableCallback$1 extends kotlin.jvm.internal.n implements t7.a {
    public OnBackPressedDispatcher$addCancellableCallback$1(Object object) {
        super(0, object, androidx.activity.OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        Object object = this.receiver;
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = (androidx.activity.OnBackPressedDispatcher) object;
        androidx.activity.OnBackPressedDispatcher.access$updateEnabledCallbacks(onBackPressedDispatcher);
    }
}
