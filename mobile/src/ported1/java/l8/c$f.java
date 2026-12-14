package l8;

/** DescriptorRenderer.kt */
public final class c$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l8.c$f e;

    static {
        l8.c$f item = new l8.c$f();
        e = item;
    }

    public c$f() {
        super(1);
    }

    public final void a(l8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$withOptions");
        java.util.Set set = l8.e.ALL_EXCEPT_ANNOTATIONS;
        item.d(set);
    }

    public Object invoke(Object object) {
        l8.f item = (l8.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
