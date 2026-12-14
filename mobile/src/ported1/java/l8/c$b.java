package l8;

/** DescriptorRenderer.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l8.c$b e;

    static {
        l8.c$b item = new l8.c$b();
        e = item;
    }

    public c$b() {
        super(1);
    }

    public final void a(l8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$withOptions");
        item.e(false);
        java.util.Set set = f7.V.d();
        item.d(set);
        item.g(true);
    }

    public Object invoke(Object object) {
        l8.f item = (l8.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
