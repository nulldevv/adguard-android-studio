package l8;

/** DescriptorRenderer.kt */
public final class c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l8.c$d e;

    static {
        l8.c$d item = new l8.c$d();
        e = item;
    }

    public c$d() {
        super(1);
    }

    public final void a(l8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$withOptions");
        java.util.Set set = f7.V.d();
        item.d(set);
        l8.b$b item2 = l8.b$b.a;
        item.l((l8.b) item2);
        l8.k item3 = l8.k.ONLY_NON_SYNTHESIZED;
        item.a(item3);
    }

    public Object invoke(Object object) {
        l8.f item = (l8.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
