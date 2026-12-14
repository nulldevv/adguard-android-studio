package N0;

/** ProtectionManager.kt */
public final class g$E0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final kotlin.jvm.internal.F i;

    public g$E0(N0.g item, kotlin.jvm.internal.F item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i$d item2 = N0.i$d.Starting;
        N0.i item3 = new N0.i(item2);
        N0.g.X(item, item3);
        kotlin.jvm.internal.F item4 = this.i;
        N0.g item5 = this.e;
        i0.c item6 = N0.g.u(item5);
        i0.e item7 = item6.t1();
        item4.e = item7;
        N0.g item8 = this.e;
        N0.i item9 = N0.g.C(item8);
        N0.i item10 = item9.a();
        kotlin.jvm.internal.F item11 = this.i;
        Object object = item11.e;
        i0.e item12 = (i0.e) object;
        N0.i item13 = item10.j(item12);
        N0.g.X(item8, item13);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
