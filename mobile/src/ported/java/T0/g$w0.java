package T0;

/** ProtectionManager.kt */
public final class g$w0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$w0(T0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        boolean flag = T0.g.B(item);
        if (!flag) {
            T0.g item2 = this.e;
            T0.i$d item3 = T0.i$d.Started;
            T0.i item4 = new T0.i(item3);
            T0.g item5 = this.e;
            T0.i item6 = T0.g.C(item5);
            n0.d item7 = item6.d();
            T0.i item8 = item4.j(item7);
            T0.g.X(item2, item8);
            return;
        }
        T0.g item9 = this.e;
        T0.g.I(item9);
        T0.g item10 = this.e;
        T0.i$d item11 = T0.i$d.Started;
        T0.i item12 = new T0.i(item11);
        T0.g item13 = this.e;
        T0.i item14 = T0.g.C(item13);
        n0.d item15 = item14.d();
        T0.i item16 = item12.j(item15);
        T0.g.X(item10, item16);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
