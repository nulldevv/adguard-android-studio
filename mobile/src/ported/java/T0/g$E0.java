package T0;

/** ProtectionManager.kt */
public final class g$E0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;
    public final kotlin.jvm.internal.G i;

    public g$E0(T0.g item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.i$d item2 = T0.i$d.Starting;
        T0.i item3 = new T0.i(item2);
        T0.g.X(item, item3);
        kotlin.jvm.internal.G item4 = this.i;
        T0.g item5 = this.e;
        n0.b item6 = T0.g.u(item5);
        n0.d item7 = item6.u8();
        item4.e = item7;
        T0.g item8 = this.e;
        T0.i item9 = T0.g.C(item8);
        T0.i item10 = item9.a();
        kotlin.jvm.internal.G item11 = this.i;
        Object object = item11.e;
        n0.d item12 = (n0.d) object;
        T0.i item13 = item10.j(item12);
        T0.g.X(item8, item13);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
