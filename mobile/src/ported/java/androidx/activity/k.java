package androidx.activity;

/** R8$$SyntheticClass */
public final class k implements android.window.OnBackInvokedCallback {
    public final t7.a a;

    public k(t7.a item) {
        this.a = item;
    }

    public final void onBackInvoked() {
        t7.a item = this.a;
        androidx.activity.OnBackPressedDispatcher$Api33Impl.a(item);
    }
}
