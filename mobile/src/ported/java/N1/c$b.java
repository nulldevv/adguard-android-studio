package N1;

/** BaseSplashActivity.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N1.c e;

    public c$b(N1.c item) {
        super(1);
        this.e = item;
    }

    public final void a(U2.a step) {
        kotlin.jvm.internal.p.g((Object) step, "step");
        N1.c item = this.e;
        N1.c.t(item, step);
    }

    public Object invoke(Object object) {
        U2.a item = (U2.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
