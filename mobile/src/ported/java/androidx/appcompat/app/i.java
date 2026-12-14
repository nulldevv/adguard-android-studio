package androidx.appcompat.app;

/** R8$$SyntheticClass */
public final class i implements android.window.OnBackInvokedCallback {
    public final androidx.appcompat.app.AppCompatDelegateImpl a;

    public i(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.a = appCompatDelegateImpl;
    }

    public final void onBackInvoked() {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.a;
        appCompatDelegateImpl.onBackPressed();
    }
}
