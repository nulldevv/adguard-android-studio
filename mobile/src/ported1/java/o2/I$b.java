package o2;

/** GenericRows.kt */
public final class I$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final o2.s0 i;
    public final o2.z0 j;
    public final o2.t0$f k;
    public final o2.A0 l;

    public I$b(C5.a item, o2.s0 item2, o2.z0 item3, o2.t0$f item4, o2.A0 item5) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
    }

    public final void a(boolean flag) {
        C5.a item = this.e;
        Boolean item2 = Boolean.valueOf(flag);
        item.b((Object) item2);
        o2.s0 item3 = this.i;
        o2.r0 item4 = item3.d();
        if (item4 == null) {
            o2.t0$f item5 = this.k;
            o2.A0 item6 = this.l;
            o2.z0 item7 = this.j;
            o2.c0.c(item5, item6, flag, item7);
            return;
        }
        o2.z0 item8 = this.j;
        item8.e(item4);
        o2.t0$f item9 = this.k;
        o2.A0 item10 = this.l;
        o2.z0 item11 = this.j;
        o2.c0.c(item9, item10, flag, item11);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
