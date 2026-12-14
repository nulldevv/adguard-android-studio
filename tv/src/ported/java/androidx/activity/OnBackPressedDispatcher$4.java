package androidx.activity;

/** OnBackPressedDispatcher.kt */
final class OnBackPressedDispatcher$4 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.activity.OnBackPressedDispatcher this$0;

    public OnBackPressedDispatcher$4(androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher) {
        super(0);
        this.this$0 = onBackPressedDispatcher;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
        androidx.activity.OnBackPressedDispatcher.access$onBackCancelled(onBackPressedDispatcher);
    }
}
