package a5;

/** ProgressSnackBuilder.kt */
public final class g$a extends kotlin.jvm.internal.r implements t7.a {
    public final a5.g e;
    public final com.google.android.material.snackbar.Snackbar i;

    public g$a(a5.g item, com.google.android.material.snackbar.Snackbar snackbar) {
        super(0);
        this.e = item;
        this.i = snackbar;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        a5.g item = this.e;
        t7.a item2 = a5.g.A(item);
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
