package V3;

/** TvFocusableNavigationFragment.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final V3.a$a e;

    static {
        V3.a$a item = new V3.a$a();
        e = item;
    }

    public a$a() {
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
