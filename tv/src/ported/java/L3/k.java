package L3;

/** LinearRecyclerPackager.kt */
public final class k extends L3.a {
    public final androidx.recyclerview.widget.RecyclerView h;
    public final L3.q i;
    public final p2.e j;

    public k(androidx.recyclerview.widget.RecyclerView recycler, L3.q orientation, p2.e bus) {
        super(recycler, bus);
        kotlin.jvm.internal.p.f((Object) recycler, "recycler");
        kotlin.jvm.internal.p.f((Object) orientation, "orientation");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        this.h = recycler;
        this.i = orientation;
        this.j = bus;
    }

    public com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager A(L3.n adapter) {
        kotlin.jvm.internal.p.f((Object) adapter, "adapter");
        L3.q item = this.i;
        int[] array = L3.k$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.h;
            android.content.Context context = ((android.view.View) recyclerView).getContext();
            kotlin.jvm.internal.p.e((Object) context, "getContext(...)");
            com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager = new com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager(context, 0);
            boolean flag = adapter.h();
            linearRecyclerLayoutManager.i(flag);
            return linearRecyclerLayoutManager;
        }
        if (value2 != 2) {
            m6.l item2 = new m6.l();
            throw item2;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.h;
        android.content.Context context2 = ((android.view.View) recyclerView2).getContext();
        kotlin.jvm.internal.p.e((Object) context2, "getContext(...)");
        com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager2 = new com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager(context2, 1);
        boolean flag2 = adapter.h();
        linearRecyclerLayoutManager2.i(flag2);
        return linearRecyclerLayoutManager2;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutManager g(L3.n item) {
        com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager = this.A(item);
        return linearRecyclerLayoutManager;
    }
}
