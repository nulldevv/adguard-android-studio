package t7;

/** DescriptorRendererImpl.kt */
public final class d$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t7.d$d$a e;

    static {
        t7.d$d$a item = new t7.d$d$a();
        e = item;
    }

    public d$d$a() {
        super(1);
    }

    public final void a(t7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$withOptions");
        java.util.Set set = item.m();
        q7.c item2 = O6.k$a.C;
        q7.c item3 = O6.k$a.D;
        q7.c[] array = new q7.c[] {item2, item3};
        java.util.List list = n6.q.p((Object[]) array);
        java.util.Set set2 = n6.V.l(set, (Iterable) list);
        item.a(set2);
    }

    public Object invoke(Object object) {
        t7.f item = (t7.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
