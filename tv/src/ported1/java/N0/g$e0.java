package N0;

/** ProtectionManager.kt */
public final class g$e0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final N0.i$b i;

    public g$e0(N0.g item, N0.i$b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.g.a0(item);
        N0.g item2 = this.e;
        N0.i$d item3 = N0.i$d.Paused;
        N0.i item4 = new N0.i(item3);
        N0.i$b item5 = this.i;
        N0.i item6 = item4.h(item5);
        N0.i$c$c item7 = N0.i$c$c.a;
        N0.i item8 = item6.i((N0.i$c) item7);
        N0.g.X(item2, item8);
        N0.g item9 = this.e;
        i0.c item10 = N0.g.u(item9);
        item10.t1();
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
