package z0;

/** Adaptation_N91.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;

    public a$b$a(java.util.List list) {
        super(1);
        this.e = list;
    }

    public final void a(c4.b rootView) {
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        java.util.List list = this.e;
        rootView.m((Iterable) list);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
