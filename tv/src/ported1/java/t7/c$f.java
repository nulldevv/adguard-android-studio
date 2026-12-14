package t7;

/** DescriptorRenderer.kt */
public final class c$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.c$f e;

    static {
        t7.c$f item = new t7.c$f();
        e = item;
    }

    public c$f() {
        super(1);
    }

    public final void a(t7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$withOptions");
        java.util.Set set = t7.e.ALL_EXCEPT_ANNOTATIONS;
        item.c(set);
    }

    public Object invoke(Object object) {
        t7.f item = (t7.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
