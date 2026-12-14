package N4;

/** AbstractRecyclerPackager.kt */
public final class a$h extends kotlin.jvm.internal.r implements t7.a {
    public final N4.a e;

    public a$h(N4.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        N4.a item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = N4.a.d(item);
        recyclerView.invalidateItemDecorations();
    }
}
