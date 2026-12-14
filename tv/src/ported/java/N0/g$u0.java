package N0;

/** ProtectionManager.kt */
public final class g$u0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$u0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.a item2 = N0.g.o(item);
        if (item2 == null) {
            return;
        }
        N0.g item3 = this.e;
        N0.g.l(item3, item2);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
