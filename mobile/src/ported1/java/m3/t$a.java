package m3;

/** JavaExecutorServiceView.kt */
public final class t$a extends java.util.concurrent.FutureTask {
    public Throwable e;

    public t$a(java.util.concurrent.Callable callable) {
        super(callable);
        kotlin.jvm.internal.p.g((Object) callable, "callable");
    }

    public final Throwable a() {
        return this.e;
    }

    public void setException(Throwable t) {
        kotlin.jvm.internal.p.g((Object) t, "t");
        super.setException(t);
        boolean flag = this.isCancelled();
        if (flag) {
            return;
        }
        this.e = t;
    }
}
