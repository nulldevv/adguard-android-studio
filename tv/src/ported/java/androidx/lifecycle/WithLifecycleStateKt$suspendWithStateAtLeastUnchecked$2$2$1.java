package androidx.lifecycle;

/** WithLifecycleState.kt */
final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$1 implements Runnable {
    final androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 $observer;
    final androidx.lifecycle.Lifecycle $this_suspendWithStateAtLeastUnchecked;

    public WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$1(androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item) {
        this.$this_suspendWithStateAtLeastUnchecked = lifecycle;
        this.$observer = item;
    }

    public final void run() {
        androidx.lifecycle.Lifecycle lifecycle = this.$this_suspendWithStateAtLeastUnchecked;
        androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 item = this.$observer;
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) item);
    }
}
