package androidx.activity;

/** OnBackPressedDispatcher.kt */
public final class OnBackPressedDispatcher$Api33Impl {
    public static final androidx.activity.OnBackPressedDispatcher$Api33Impl INSTANCE;

    static {
        androidx.activity.OnBackPressedDispatcher$Api33Impl api33Impl = new androidx.activity.OnBackPressedDispatcher$Api33Impl();
        INSTANCE = api33Impl;
    }

    private OnBackPressedDispatcher$Api33Impl() {}

    public static void a(B6.a item) {
        androidx.activity.OnBackPressedDispatcher$Api33Impl.createOnBackInvokedCallback$lambda$0(item);
    }

    private static final void createOnBackInvokedCallback$lambda$0(B6.a item) {
        kotlin.jvm.internal.p.f((Object) item, "$onBackInvoked");
        item.invoke();
    }

    public final android.window.OnBackInvokedCallback createOnBackInvokedCallback(B6.a onBackInvoked) {
        kotlin.jvm.internal.p.f((Object) onBackInvoked, "onBackInvoked");
        androidx.activity.k item = new androidx.activity.k(onBackInvoked);
        return item;
    }

    public final void registerOnBackInvokedCallback(Object dispatcher, int value, Object callback) {
        kotlin.jvm.internal.p.f(dispatcher, "dispatcher");
        kotlin.jvm.internal.p.f(callback, "callback");
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher = (android.window.OnBackInvokedDispatcher) dispatcher;
        android.window.OnBackInvokedCallback onBackInvokedCallback = (android.window.OnBackInvokedCallback) callback;
        onBackInvokedDispatcher.registerOnBackInvokedCallback(value, onBackInvokedCallback);
    }

    public final void unregisterOnBackInvokedCallback(Object dispatcher, Object callback) {
        kotlin.jvm.internal.p.f(dispatcher, "dispatcher");
        kotlin.jvm.internal.p.f(callback, "callback");
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher = (android.window.OnBackInvokedDispatcher) dispatcher;
        android.window.OnBackInvokedCallback onBackInvokedCallback = (android.window.OnBackInvokedCallback) callback;
        onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
    }
}
