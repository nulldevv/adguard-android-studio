package b5;

/** SnackbarWrapper.kt */
public abstract class c {
    public final com.google.android.material.snackbar.Snackbar a;

    public c(com.google.android.material.snackbar.Snackbar snackbar) {
        kotlin.jvm.internal.p.g((Object) snackbar, "snackbar");
        this.a = snackbar;
    }

    public final void a() {
        com.google.android.material.snackbar.Snackbar snackbar = this.a;
        snackbar.dismiss();
    }

    public final com.google.android.material.snackbar.Snackbar b() {
        return this.a;
    }

    public final void c(boolean flag) {
        if (!flag) {
            com.google.android.material.snackbar.Snackbar snackbar = this.a;
            snackbar.dismiss();
            return;
        }
        com.google.android.material.snackbar.Snackbar snackbar2 = this.a;
        snackbar2.show();
    }

    public final void d() {
        com.google.android.material.snackbar.Snackbar snackbar = this.a;
        snackbar.show();
    }
}
