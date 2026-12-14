package T0;

/** ProtectionManager.kt */
public final class g$S0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;
    public final java.util.concurrent.CountDownLatch i;

    public g$S0(T0.g item, java.util.concurrent.CountDownLatch countDownLatch) {
        super(1);
        this.e = item;
        this.i = countDownLatch;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.i$b item2 = T0.i$b.NoCause;
        T0.g.e(item, item2);
        java.util.concurrent.CountDownLatch countDownLatch = this.i;
        countDownLatch.countDown();
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
