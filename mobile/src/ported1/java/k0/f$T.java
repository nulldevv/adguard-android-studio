package k0;

/** TimelineTerminal_N88.kt */
public final class f$T extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k0.f e;

    public f$T(k0.f item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        k0.f item = this.e;
        X3.c item2 = k0.f.l(item);
        L1.C item3 = new L1.C((java.util.List) null, (Boolean) null, (Boolean) null, (Boolean) null, 15, (kotlin.jvm.internal.h) null);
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
