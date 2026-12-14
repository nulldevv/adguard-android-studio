package Y3;

/** SnackbarWrapper.kt */
public abstract class b {
    public final com.google.android.material.snackbar.Snackbar a;

    public b(com.google.android.material.snackbar.Snackbar snackbar) {
        kotlin.jvm.internal.p.f((Object) snackbar, "snackbar");
        this.a = snackbar;
    }

    public final void a() {
        com.google.android.material.snackbar.Snackbar snackbar = this.a;
        snackbar.dismiss();
    }

    public final void b() {
        com.google.android.material.snackbar.Snackbar snackbar = this.a;
        snackbar.show();
    }
}
