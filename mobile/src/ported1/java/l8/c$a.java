package l8;

/** DescriptorRenderer.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l8.c$a e;

    static {
        l8.c$a item = new l8.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final void a(l8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$withOptions");
        item.e(false);
        java.util.Set set = f7.V.d();
        item.d(set);
    }

    public Object invoke(Object object) {
        l8.f item = (l8.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
