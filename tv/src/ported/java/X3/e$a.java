package X3;

/** DefaultSnackBuilder.kt */
public final class e$a extends kotlin.jvm.internal.r implements B6.a {
    public final X3.e e;
    public final com.google.android.material.snackbar.Snackbar i;

    public e$a(X3.e item, com.google.android.material.snackbar.Snackbar snackbar) {
        super(0);
        this.e = item;
        this.i = snackbar;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        X3.e item = this.e;
        B6.a item2 = X3.e.y(item);
        if (item2 == null) {
            com.google.android.material.snackbar.Snackbar snackbar = this.i;
            snackbar.dismiss();
            return;
        }
        item2.invoke();
        com.google.android.material.snackbar.Snackbar snackbar2 = this.i;
        snackbar2.dismiss();
    }
}
