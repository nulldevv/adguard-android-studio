package androidx.lifecycle;

/** WithLifecycleState.kt */
final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final X7.D $lifecycleDispatcher;
    final androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 $observer;
    final androidx.lifecycle.Lifecycle $this_suspendWithStateAtLeastUnchecked;

    public WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2(X7.D item, androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item2) {
        super(1);
        this.$lifecycleDispatcher = item;
        this.$this_suspendWithStateAtLeastUnchecked = lifecycle;
        this.$observer = item2;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        X7.D item = this.$lifecycleDispatcher;
        r6.h item2 = r6.h.e;
        boolean flag = item.isDispatchNeeded((r6.g) item2);
        if (!flag) {
            androidx.lifecycle.Lifecycle lifecycle = this.$this_suspendWithStateAtLeastUnchecked;
            androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item3 = this.$observer;
            lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) item3);
            return;
        }
        X7.D item4 = this.$lifecycleDispatcher;
        androidx.lifecycle.Lifecycle lifecycle2 = this.$this_suspendWithStateAtLeastUnchecked;
        androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item5 = this.$observer;
        androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$1 item6 = new androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$1(lifecycle2, item5);
        item4.dispatch((r6.g) item2, (Runnable) item6);
    }
}
