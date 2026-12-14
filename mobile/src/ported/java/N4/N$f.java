package N4;

/** RVFastScroller.kt */
public final class N$f extends kotlin.jvm.internal.r implements t7.a {
    public final N4.N e;

    public N$f(N4.N item) {
        super(0);
        this.e = item;
    }

    public final com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager a() {
        N4.N item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = N4.N.c(item);
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.p.e((Object) layoutManager, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager");
        return (com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) layoutManager;
    }

    public Object invoke() {
        com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager = this.a();
        return linearRecyclerLayoutManager;
    }
}
