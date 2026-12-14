package l8;

/** DescriptorRendererImpl.kt */
public final class d$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l8.d$d$a e;

    static {
        l8.d$d$a item = new l8.d$d$a();
        e = item;
    }

    public d$d$a() {
        super(1);
    }

    public final void a(l8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$withOptions");
        java.util.Set set = item.m();
        i8.c item2 = G7.k$a.C;
        i8.c item3 = G7.k$a.D;
        i8.c[] array = new i8.c[] {item2, item3};
        java.util.List list = f7.q.p((Object[]) array);
        java.util.Set set2 = f7.V.l(set, (Iterable) list);
        item.b(set2);
    }

    public Object invoke(Object object) {
        l8.f item = (l8.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
