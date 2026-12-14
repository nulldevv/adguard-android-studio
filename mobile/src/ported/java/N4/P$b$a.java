package N4;

/** RecyclerAdapter.kt */
public final class P$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final N4.P e;

    public P$b$a(N4.P item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        N4.P item = this.e;
        java.util.List list = ((androidx.recyclerview.widget.ListAdapter) item).getCurrentList();
        int value = list.size();
        ((androidx.recyclerview.widget.RecyclerView$Adapter) item).notifyItemRangeChanged(0, value);
    }
}
