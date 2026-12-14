package androidx.activity;

/** R8$$SyntheticClass */
public final class k implements android.window.OnBackInvokedCallback {
    public final B6.a a;

    public k(B6.a item) {
        this.a = item;
    }

    public final void onBackInvoked() {
        B6.a item = this.a;
        androidx.activity.OnBackPressedDispatcher$Api33Impl.a(item);
    }
}
