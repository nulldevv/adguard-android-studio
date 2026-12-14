package L3;

/** AbstractRecyclerPackager.kt */
public final class a$g extends kotlin.jvm.internal.r implements B6.a {
    public final L3.a e;

    public a$g(L3.a item) {
        super(0);
        this.e = item;
    }

    public final U7.h a() {
        L3.a item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = L3.a.d(item);
        U7.h item2 = androidx.core.view.ViewGroupKt.getChildren((android.view.ViewGroup) recyclerView);
        L3.a item3 = this.e;
        L3.a$g$a item4 = new L3.a$g$a(item3);
        return U7.k.y(item2, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke() {
        U7.h item = this.a();
        return item;
    }
}
