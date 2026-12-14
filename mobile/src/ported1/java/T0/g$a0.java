package T0;

/** ProtectionManager.kt */
public final class g$a0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;
    public final T0.i$c i;

    public g$a0(T0.g item, T0.i$c item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.i item2 = T0.g.C(item);
        T0.i$d item3 = item2.f();
        T0.i$d item4 = T0.i$d.Paused;
        if (item3 == item4) {
            T0.g item5 = this.e;
            T0.i item6 = new T0.i(item4);
            T0.i$c item7 = this.i;
            T0.i item8 = item6.i(item7);
            T0.g.X(item5, item8);
            T0.g item9 = this.e;
            n0.b item10 = T0.g.u(item9);
            item10.u8();
            return;
        }
        T0.g item11 = this.e;
        T0.g.a0(item11);
        T0.g item12 = this.e;
        T0.i item13 = new T0.i(item4);
        T0.i$c item14 = this.i;
        T0.i item15 = item13.i(item14);
        T0.g.X(item12, item15);
        T0.g item16 = this.e;
        n0.b item17 = T0.g.u(item16);
        item17.u8();
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
