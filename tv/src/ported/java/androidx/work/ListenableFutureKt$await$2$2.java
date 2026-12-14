package androidx.work;

/** ListenableFuture.kt */
public final class ListenableFutureKt$await$2$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final W4.a $this_await;

    public ListenableFutureKt$await$2$2(W4.a item) {
        super(1);
        this.$this_await = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        W4.a item = this.$this_await;
        ((java.util.concurrent.Future) item).cancel(false);
    }
}
