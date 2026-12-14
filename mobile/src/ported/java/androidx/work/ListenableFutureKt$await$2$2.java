package androidx.work;

/** ListenableFuture.kt */
public final class ListenableFutureKt$await$2$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final a6.a $this_await;

    public ListenableFutureKt$await$2$2(a6.a item) {
        super(1);
        this.$this_await = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        a6.a item = this.$this_await;
        ((java.util.concurrent.Future) item).cancel(false);
    }
}
