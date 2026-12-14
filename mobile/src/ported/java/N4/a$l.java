package N4;

/** AbstractRecyclerPackager.kt */
public final class a$l extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$l(Object object) {
        super(1, object, N4.X.class, "processOnSnackCreated", "processOnSnackCreated(Lcom/google/android/material/snackbar/Snackbar;)V", 0);
    }

    public final void b(com.google.android.material.snackbar.Snackbar p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        N4.X item = (N4.X) object;
        item.b(p0);
    }

    public Object invoke(Object object) {
        com.google.android.material.snackbar.Snackbar snackbar = (com.google.android.material.snackbar.Snackbar) object;
        this.b(snackbar);
        e7.E item = e7.E.a;
        return item;
    }
}
