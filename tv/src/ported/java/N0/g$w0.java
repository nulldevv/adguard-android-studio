package N0;

/** ProtectionManager.kt */
public final class g$w0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$w0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        boolean flag = N0.g.B(item);
        if (!flag) {
            N0.g item2 = this.e;
            N0.i$d item3 = N0.i$d.Started;
            N0.i item4 = new N0.i(item3);
            N0.g item5 = this.e;
            N0.i item6 = N0.g.C(item5);
            i0.e item7 = item6.d();
            N0.i item8 = item4.j(item7);
            N0.g.X(item2, item8);
            return;
        }
        N0.g item9 = this.e;
        N0.g.I(item9);
        N0.g item10 = this.e;
        N0.i$d item11 = N0.i$d.Started;
        N0.i item12 = new N0.i(item11);
        N0.g item13 = this.e;
        N0.i item14 = N0.g.C(item13);
        i0.e item15 = item14.d();
        N0.i item16 = item12.j(item15);
        N0.g.X(item10, item16);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
