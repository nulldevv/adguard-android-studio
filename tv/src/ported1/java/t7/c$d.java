package t7;

/** DescriptorRenderer.kt */
public final class c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.c$d e;

    static {
        t7.c$d item = new t7.c$d();
        e = item;
    }

    public c$d() {
        super(1);
    }

    public final void a(t7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$withOptions");
        java.util.Set set = n6.V.d();
        item.c(set);
        t7.b$b item2 = t7.b$b.a;
        item.l((t7.b) item2);
        t7.k item3 = t7.k.ONLY_NON_SYNTHESIZED;
        item.d(item3);
    }

    public Object invoke(Object object) {
        t7.f item = (t7.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
