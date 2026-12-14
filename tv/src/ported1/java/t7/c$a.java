package t7;

/** DescriptorRenderer.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.c$a e;

    static {
        t7.c$a item = new t7.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final void a(t7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$withOptions");
        item.e(false);
        java.util.Set set = n6.V.d();
        item.c(set);
    }

    public Object invoke(Object object) {
        t7.f item = (t7.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
