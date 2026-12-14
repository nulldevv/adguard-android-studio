package G1;

/** TvFocusableNavigationFragment.kt */
public final class J$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G1.J$a e;

    static {
        G1.J$a item = new G1.J$a();
        e = item;
    }

    public J$a() {
        super(1);
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        it.requestFocus();
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        m6.E item = m6.E.a;
        return item;
    }
}
