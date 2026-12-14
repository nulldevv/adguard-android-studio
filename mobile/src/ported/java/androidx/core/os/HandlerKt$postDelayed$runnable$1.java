package androidx.core.os;

/** Handler.kt */
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    final t7.a $action;

    public HandlerKt$postDelayed$runnable$1(t7.a item) {
        this.$action = item;
    }

    public final void run() {
        t7.a item = this.$action;
        item.invoke();
    }
}
