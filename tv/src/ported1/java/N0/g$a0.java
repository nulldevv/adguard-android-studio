package N0;

/** ProtectionManager.kt */
public final class g$a0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final N0.i$c i;

    public g$a0(N0.g item, N0.i$c item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i item2 = N0.g.C(item);
        N0.i$d item3 = item2.f();
        N0.i$d item4 = N0.i$d.Paused;
        if (item3 == item4) {
            N0.g item5 = this.e;
            N0.i item6 = new N0.i(item4);
            N0.i$c item7 = this.i;
            N0.i item8 = item6.i(item7);
            N0.g.X(item5, item8);
            N0.g item9 = this.e;
            i0.c item10 = N0.g.u(item9);
            item10.t1();
            return;
        }
        N0.g item11 = this.e;
        N0.g.a0(item11);
        N0.g item12 = this.e;
        N0.i item13 = new N0.i(item4);
        N0.i$c item14 = this.i;
        N0.i item15 = item13.i(item14);
        N0.g.X(item12, item15);
        N0.g item16 = this.e;
        i0.c item17 = N0.g.u(item16);
        item17.t1();
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
