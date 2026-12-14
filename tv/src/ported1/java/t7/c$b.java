package t7;

/** DescriptorRenderer.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.c$b e;

    static {
        t7.c$b item = new t7.c$b();
        e = item;
    }

    public c$b() {
        super(1);
    }

    public final void a(t7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$withOptions");
        item.e(false);
        java.util.Set set = n6.V.d();
        item.c(set);
        item.g(true);
    }

    public Object invoke(Object object) {
        t7.f item = (t7.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
