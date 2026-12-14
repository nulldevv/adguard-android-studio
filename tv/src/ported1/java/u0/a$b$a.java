package u0;

/** Adaptation_N91.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;

    public a$b$a(java.util.List list) {
        super(1);
        this.e = list;
    }

    public final void a(f3.b rootView) {
        kotlin.jvm.internal.p.f((Object) rootView, "rootView");
        java.util.List list = this.e;
        rootView.j((Iterable) list);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
