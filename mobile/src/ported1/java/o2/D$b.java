package o2;

/** GenericRows.kt */
public final class D$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z0 e;
    public final o2.y0 i;
    public final C5.a j;

    public D$b(o2.z0 item, o2.y0 item2, C5.a item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final Boolean a(o2.D it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o2.z0 item = this.e;
        o2.y0 item2 = this.i;
        o2.A0 item3 = item2.e();
        C5.a item4 = this.j;
        C5.a item5 = o2.D.i(it);
        o2.s0 item6 = it.a();
        boolean flag = o2.I.g(item, item3, item4, item5, item6);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        o2.D item = (o2.D) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
