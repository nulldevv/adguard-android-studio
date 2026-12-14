package androidx.core.os;

/** Handler.kt */
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    final B6.a $action;

    public HandlerKt$postDelayed$runnable$1(B6.a item) {
        this.$action = item;
    }

    public final void run() {
        B6.a item = this.$action;
        item.invoke();
    }
}
