package androidx.core.view;

/** View.kt */
public final class ViewKt$postDelayed$runnable$1 implements Runnable {
    final B6.a $action;

    public ViewKt$postDelayed$runnable$1(B6.a item) {
        this.$action = item;
    }

    public final void run() {
        B6.a item = this.$action;
        item.invoke();
    }
}
