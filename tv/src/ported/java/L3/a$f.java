package L3;

/** AbstractRecyclerPackager.kt */
public final class a$f extends kotlin.jvm.internal.r implements B6.a {
    public final L3.a e;

    public a$f(L3.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        L3.a item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = L3.a.d(item);
        recyclerView.invalidateItemDecorations();
    }
}
