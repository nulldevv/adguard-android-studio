package a5;

/** DismissCallback.kt */
public final class f extends com.google.android.material.snackbar.Snackbar$Callback {
    public final t7.a a;

    public f(t7.a payload) {
        super();
        kotlin.jvm.internal.p.g((Object) payload, "payload");
        this.a = payload;
    }

    public void onDismissed(com.google.android.material.snackbar.Snackbar snackbar, int value) {
        super.onDismissed(snackbar, value);
        t7.a item = this.a;
        item.invoke();
    }

    public void onDismissed(Object object, int value) {
        com.google.android.material.snackbar.Snackbar snackbar = (com.google.android.material.snackbar.Snackbar) object;
        this.onDismissed(snackbar, value);
    }
}
