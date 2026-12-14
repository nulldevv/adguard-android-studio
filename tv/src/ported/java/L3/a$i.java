package L3;

/** AbstractRecyclerPackager.kt */
public final class a$i extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$i(Object object) {
        super(1, object, L3.t.class, "processOnSnackCreated", "processOnSnackCreated(Lcom/google/android/material/snackbar/Snackbar;)V", 0);
    }

    public Object invoke(Object object) {
        com.google.android.material.snackbar.Snackbar snackbar = (com.google.android.material.snackbar.Snackbar) object;
        this.t(snackbar);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(com.google.android.material.snackbar.Snackbar p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        L3.t item = (L3.t) object;
        item.b(p0);
    }
}
