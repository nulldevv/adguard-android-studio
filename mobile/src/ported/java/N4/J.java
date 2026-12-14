package N4;

/** LinearRecyclerPackager.kt */
public final class J extends N4.a {
    public final androidx.recyclerview.widget.RecyclerView k;
    public final N4.T l;
    public final m3.e m;

    public J(androidx.recyclerview.widget.RecyclerView recycler, N4.T orientation, m3.e bus) {
        super(recycler, bus);
        kotlin.jvm.internal.p.g((Object) recycler, "recycler");
        kotlin.jvm.internal.p.g((Object) orientation, "orientation");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        this.k = recycler;
        this.l = orientation;
        this.m = bus;
    }

    public com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager S(N4.P adapter) {
        kotlin.jvm.internal.p.g((Object) adapter, "adapter");
        N4.T item = this.l;
        int[] array = N4.J$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.k;
            android.content.Context context = ((android.view.View) recyclerView).getContext();
            kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
            com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager = new com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager(context, 0);
            boolean flag = adapter.j();
            linearRecyclerLayoutManager.i(flag);
            return linearRecyclerLayoutManager;
        }
        if (value2 != 2) {
            e7.l item2 = new e7.l();
            throw item2;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.k;
        android.content.Context context2 = ((android.view.View) recyclerView2).getContext();
        kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
        com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager2 = new com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager(context2, 1);
        boolean flag2 = adapter.j();
        linearRecyclerLayoutManager2.i(flag2);
        return linearRecyclerLayoutManager2;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutManager k(N4.P item) {
        com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager = this.S(item);
        return linearRecyclerLayoutManager;
    }
}
