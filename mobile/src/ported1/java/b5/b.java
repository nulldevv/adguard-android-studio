package b5;

/** ProgressSnackbarWrapper.kt */
public final class b extends b5.c {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP b;

    public b(com.google.android.material.snackbar.Snackbar snackbar, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP constructITIP) {
        super(snackbar);
        kotlin.jvm.internal.p.g((Object) snackbar, "snackbar");
        this.b = constructITIP;
    }

    public void e(int value) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP constructITIP = this.b;
        if (constructITIP == null) {
            return;
        }
        constructITIP.setProgress(value);
    }

    public final void f(int value) {
        com.google.android.material.snackbar.Snackbar snackbar = this.b();
        snackbar.show();
        this.e(value);
    }
}
