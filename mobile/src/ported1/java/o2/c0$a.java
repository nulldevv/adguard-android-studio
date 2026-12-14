package o2;

/** OutcomeDelivery.kt */
public final class c0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.A0 e;
    public final o2.z0 i;

    public c0$a(o2.A0 item, o2.z0 item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(o2.N0 result) {
        kotlin.jvm.internal.p.g((Object) result, "result");
        boolean flag = result instanceof o2.N0$a;
        if (!flag) {
            v3.d item = v3.d.a;
            Class type = m3.N.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            Object object = item.f((Object) kClass, (String) null);
            m3.N item2 = (m3.N) object;
            m3.L item3 = item2.a();
            o2.A0 item4 = this.e;
            o2.z0 item5 = this.i;
            o2.c0$a$a item6 = new o2.c0$a$a(result, item4, item5);
            m3.M.a(item3, (t7.a) item6);
            return;
        }
        o2.A0 item7 = this.e;
        o2.z0 item8 = this.i;
        o2.c0.a(result, item7, item8);
    }

    public Object invoke(Object object) {
        o2.N0 item = (o2.N0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
