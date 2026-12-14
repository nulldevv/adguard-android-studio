package X3;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnClickListener {
    public final X3.e e;
    public final com.google.android.material.snackbar.Snackbar i;

    public d(X3.e item, com.google.android.material.snackbar.Snackbar snackbar) {
        this.e = item;
        this.i = snackbar;
    }

    public final void onClick(android.view.View view) {
        X3.e item = this.e;
        com.google.android.material.snackbar.Snackbar snackbar = this.i;
        X3.e.x(item, snackbar, view);
    }
}
