package N4;

/** AbstractRecyclerPackager.kt */
public final class a$i extends kotlin.jvm.internal.r implements t7.a {
    public final N4.a e;

    public a$i(N4.a item) {
        super(0);
        this.e = item;
    }

    public final M8.h a() {
        N4.a item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = N4.a.d(item);
        M8.h item2 = androidx.core.view.ViewGroupKt.getChildren((android.view.ViewGroup) recyclerView);
        N4.a item3 = this.e;
        N4.a$i$a item4 = new N4.a$i$a(item3);
        return M8.k.y(item2, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke() {
        M8.h item = this.a();
        return item;
    }
}
