package a5;

/** DefaultSnackBuilder.kt */
public final class e$a extends kotlin.jvm.internal.r implements t7.a {
    public final a5.e e;
    public final com.google.android.material.snackbar.Snackbar i;

    public e$a(a5.e item, com.google.android.material.snackbar.Snackbar snackbar) {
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
        a5.e item = this.e;
        t7.a item2 = a5.e.C(item);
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
