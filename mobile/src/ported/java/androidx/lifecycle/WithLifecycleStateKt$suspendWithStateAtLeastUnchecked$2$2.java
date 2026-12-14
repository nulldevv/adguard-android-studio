package androidx.lifecycle;

/** WithLifecycleState.kt */
final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final P8.D $lifecycleDispatcher;
    final androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 $observer;
    final androidx.lifecycle.Lifecycle $this_suspendWithStateAtLeastUnchecked;

    public WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2(P8.D item, androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item2) {
        super(1);
        this.$lifecycleDispatcher = item;
        this.$this_suspendWithStateAtLeastUnchecked = lifecycle;
        this.$observer = item2;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        P8.D item = this.$lifecycleDispatcher;
        j7.h item2 = j7.h.e;
        boolean flag = item.isDispatchNeeded((j7.g) item2);
        if (!flag) {
            androidx.lifecycle.Lifecycle lifecycle = this.$this_suspendWithStateAtLeastUnchecked;
            androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item3 = this.$observer;
            lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) item3);
            return;
        }
        P8.D item4 = this.$lifecycleDispatcher;
        androidx.lifecycle.Lifecycle lifecycle2 = this.$this_suspendWithStateAtLeastUnchecked;
        androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item5 = this.$observer;
        androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$1 item6 = new androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$1(lifecycle2, item5);
        item4.dispatch((j7.g) item2, (Runnable) item6);
    }
}
