package l8;

/** DescriptorRenderer.kt */
public final class c$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l8.c$i e;

    static {
        l8.c$i item = new l8.c$i();
        e = item;
    }

    public c$i() {
        super(1);
    }

    public final void a(l8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$withOptions");
        item.e(false);
        java.util.Set set = f7.V.d();
        item.d(set);
        l8.b$b item2 = l8.b$b.a;
        item.l((l8.b) item2);
        item.p(true);
        l8.k item3 = l8.k.NONE;
        item.a(item3);
        item.j(true);
        item.i(true);
        item.g(true);
        item.c(true);
    }

    public Object invoke(Object object) {
        l8.f item = (l8.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
