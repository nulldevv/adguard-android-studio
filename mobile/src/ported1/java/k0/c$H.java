package k0;

/** TimelineTerminal_N85.kt */
public final class c$H extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k0.c e;

    public c$H(k0.c item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String json) {
        kotlin.jvm.internal.p.g((Object) json, "json");
        k0.c item = this.e;
        X3.c item2 = k0.c.l(item);
        G1.t$a item3 = G1.t.l;
        a4.a item4 = new a4.a((X3.a) item3);
        Object object = item2.b(json, (X3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
