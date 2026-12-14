package k;

/** UpdatesAutomatableModule.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.concurrent.CountDownLatch e;

    public d$a(java.util.concurrent.CountDownLatch countDownLatch) {
        super(1);
        this.e = countDownLatch;
    }

    public final void a(P2.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof P2.d$a;
        if (!flag) {
            return;
        }
        java.util.concurrent.CountDownLatch countDownLatch = this.e;
        countDownLatch.countDown();
    }

    public Object invoke(Object object) {
        P2.d item = (P2.d) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
