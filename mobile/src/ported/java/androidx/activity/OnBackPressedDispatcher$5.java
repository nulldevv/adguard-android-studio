package androidx.activity;

/** OnBackPressedDispatcher.kt */
final class OnBackPressedDispatcher$5 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.activity.OnBackPressedDispatcher this$0;

    public OnBackPressedDispatcher$5(androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher) {
        super(0);
        this.this$0 = onBackPressedDispatcher;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
        onBackPressedDispatcher.onBackPressed();
    }
}
