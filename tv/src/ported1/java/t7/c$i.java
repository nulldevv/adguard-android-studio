package t7;

/** DescriptorRenderer.kt */
public final class c$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.c$i e;

    static {
        t7.c$i item = new t7.c$i();
        e = item;
    }

    public c$i() {
        super(1);
    }

    public final void a(t7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$withOptions");
        item.e(false);
        java.util.Set set = n6.V.d();
        item.c(set);
        t7.b$b item2 = t7.b$b.a;
        item.l((t7.b) item2);
        item.p(true);
        t7.k item3 = t7.k.NONE;
        item.d(item3);
        item.j(true);
        item.i(true);
        item.g(true);
        item.b(true);
    }

    public Object invoke(Object object) {
        t7.f item = (t7.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
