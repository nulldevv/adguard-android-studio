package a5;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnClickListener {
    public final a5.e e;
    public final com.google.android.material.snackbar.Snackbar i;

    public d(a5.e item, com.google.android.material.snackbar.Snackbar snackbar) {
        this.e = item;
        this.i = snackbar;
    }

    public final void onClick(android.view.View view) {
        a5.e item = this.e;
        com.google.android.material.snackbar.Snackbar snackbar = this.i;
        a5.e.B(item, snackbar, view);
    }
}
