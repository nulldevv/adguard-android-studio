package t7;

/** DescriptorRenderer.kt */
public final class c$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.c$e e;

    static {
        t7.c$e item = new t7.c$e();
        e = item;
    }

    public c$e() {
        super(1);
    }

    public final void a(t7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$withOptions");
        item.h(true);
        t7.b$a item2 = t7.b$a.a;
        item.l((t7.b) item2);
        java.util.Set set = t7.e.ALL;
        item.c(set);
    }

    public Object invoke(Object object) {
        t7.f item = (t7.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
