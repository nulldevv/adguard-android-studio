package N0;

/** ProtectionManager.kt */
public final class g$S0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final java.util.concurrent.CountDownLatch i;

    public g$S0(N0.g item, java.util.concurrent.CountDownLatch countDownLatch) {
        super(1);
        this.e = item;
        this.i = countDownLatch;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i$b item2 = N0.i$b.NoCause;
        N0.g.e(item, item2);
        java.util.concurrent.CountDownLatch countDownLatch = this.i;
        countDownLatch.countDown();
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
