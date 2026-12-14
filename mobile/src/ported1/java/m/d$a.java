package m;

/** UpdatesAutomatableModule.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.concurrent.CountDownLatch e;

    public d$a(java.util.concurrent.CountDownLatch countDownLatch) {
        super(1);
        this.e = countDownLatch;
    }

    public final void a(M3.d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof M3.d$a;
        if (!flag) {
            return;
        }
        java.util.concurrent.CountDownLatch countDownLatch = this.e;
        countDownLatch.countDown();
    }

    public Object invoke(Object object) {
        M3.d item = (M3.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
