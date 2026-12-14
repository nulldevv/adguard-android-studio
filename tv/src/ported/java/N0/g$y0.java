package N0;

/** ProtectionManager.kt */
public final class g$y0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$y0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        F2.a item = N0.g.v();
        item.info("Pause timer expired, auto-resuming protection");
        N0.g item2 = this.e;
        N0.h$a.a((N0.h) item2, (y4.c) null, 1, (Object) null);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
