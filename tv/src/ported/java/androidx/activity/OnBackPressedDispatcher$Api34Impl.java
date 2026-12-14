package androidx.activity;

/** OnBackPressedDispatcher.kt */
public final class OnBackPressedDispatcher$Api34Impl {
    public static final androidx.activity.OnBackPressedDispatcher$Api34Impl INSTANCE;

    static {
        androidx.activity.OnBackPressedDispatcher$Api34Impl api34Impl = new androidx.activity.OnBackPressedDispatcher$Api34Impl();
        INSTANCE = api34Impl;
    }

    private OnBackPressedDispatcher$Api34Impl() {}

    public final android.window.OnBackInvokedCallback createOnBackAnimationCallback(kotlin.jvm.functions.Function1 onBackStarted, kotlin.jvm.functions.Function1 onBackProgressed, B6.a onBackInvoked, B6.a onBackCancelled) {
        kotlin.jvm.internal.p.f((Object) onBackStarted, "onBackStarted");
        kotlin.jvm.internal.p.f((Object) onBackProgressed, "onBackProgressed");
        kotlin.jvm.internal.p.f((Object) onBackInvoked, "onBackInvoked");
        kotlin.jvm.internal.p.f((Object) onBackCancelled, "onBackCancelled");
        androidx.activity.OnBackPressedDispatcher$Api34Impl$createOnBackAnimationCallback$1 item = new androidx.activity.OnBackPressedDispatcher$Api34Impl$createOnBackAnimationCallback$1(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        return item;
    }
}
