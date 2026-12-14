package N0;

/** ProtectionManager.kt */
public final class g$d0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$d0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        S0.a item2 = N0.g.y(item);
        long value = item2.k0();
        N0.g.T(item, value);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
