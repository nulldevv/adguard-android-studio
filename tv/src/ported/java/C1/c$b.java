package C1;

/** BaseSplashActivity.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C1.c e;

    public c$b(C1.c item) {
        super(1);
        this.e = item;
    }

    public final void a(Z1.a step) {
        kotlin.jvm.internal.p.f((Object) step, "step");
        C1.c item = this.e;
        C1.c.m(item, step);
    }

    public Object invoke(Object object) {
        Z1.a item = (Z1.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
