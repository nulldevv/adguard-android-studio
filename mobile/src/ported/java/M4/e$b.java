package M4;

/** PopupRecyclerPackager.kt */
public final class e$b extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;
    public final M4.e i;

    public e$b(t7.a item, M4.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        t7.a item = this.e;
        item.invoke();
        M4.e item2 = this.i;
        android.widget.PopupWindow popupWindow = M4.e.b(item2);
        if (popupWindow != null) {
            popupWindow.setExitTransition((android.transition.Transition) null);
            return;
        }
    }
}
