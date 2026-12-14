package androidx.core.view;

/** View.kt */
public final class ViewKt$postDelayed$runnable$1 implements Runnable {
    final t7.a $action;

    public ViewKt$postDelayed$runnable$1(t7.a item) {
        this.$action = item;
    }

    public final void run() {
        t7.a item = this.$action;
        item.invoke();
    }
}
