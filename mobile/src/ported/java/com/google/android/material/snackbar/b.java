package com.google.android.material.snackbar;

/** R8$$SyntheticClass */
public final class b implements android.view.View.OnClickListener {
    public final com.google.android.material.snackbar.Snackbar e;
    public final android.view.View.OnClickListener i;

    public b(com.google.android.material.snackbar.Snackbar snackbar, android.view.View.OnClickListener onClickListener) {
        this.e = snackbar;
        this.i = onClickListener;
    }

    public final void onClick(android.view.View view) {
        com.google.android.material.snackbar.Snackbar snackbar = this.e;
        android.view.View.OnClickListener onClickListener = this.i;
        com.google.android.material.snackbar.Snackbar.a(snackbar, onClickListener, view);
    }
}
