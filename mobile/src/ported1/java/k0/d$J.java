package k0;

/** TimelineTerminal_N86.kt */
public final class d$J extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k0.d e;

    public d$J(k0.d item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        k0.d item = this.e;
        X3.c item2 = k0.d.l(item);
        H1.s item3 = new H1.s((java.util.List) null, (Boolean) null, (Boolean) null, (Boolean) null, 15, (kotlin.jvm.internal.h) null);
        a4.a item4 = new a4.a((X3.a) item3);
        Object object = item2.b(it, (X3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
