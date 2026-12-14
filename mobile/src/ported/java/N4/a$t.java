package N4;

/** AbstractRecyclerPackager.kt */
public final class a$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.a e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final N4.P$d j;
    public final kotlin.jvm.functions.Function1 k;
    public final com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager l;

    public a$t(N4.a item, androidx.recyclerview.widget.RecyclerView recyclerView, N4.P$d item2, kotlin.jvm.functions.Function1 function1, com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager lifecycleOwnerManager) {
        super(1);
        this.e = item;
        this.i = recyclerView;
        this.j = item2;
        this.k = function1;
        this.l = lifecycleOwnerManager;
    }

    public final void a(N4.a0 handler) {
        kotlin.jvm.internal.p.g((Object) handler, "handler");
        boolean flag = handler instanceof N4.m;
        if (!flag) {
            boolean flag2 = handler instanceof N4.l;
            if (!flag2) {
                boolean flag3 = handler instanceof N4.f;
                if (!flag3) {
                    return;
                }
                N4.a item = this.e;
                N4.f item2 = (N4.f) handler;
                androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
                N4.P$d item3 = this.j;
                kotlin.jvm.functions.Function1 function1 = this.k;
                R4.b item4 = N4.a.f(item, item2, recyclerView, item3, function1);
                com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager lifecycleOwnerManager = this.l;
                if (lifecycleOwnerManager == null) {
                    if (lifecycleOwnerManager == null) {
                        return;
                    }
                    N4.a$t$f item5 = new N4.a$t$f(item4);
                    lifecycleOwnerManager.b((t7.a) item5);
                    return;
                }
                N4.a$t$e item6 = new N4.a$t$e(item4);
                lifecycleOwnerManager.a((t7.a) item6);
                if (lifecycleOwnerManager == null) {
                    return;
                }
                N4.a$t$f item7 = new N4.a$t$f(item4);
                lifecycleOwnerManager.b((t7.a) item7);
                return;
            }
            N4.a item8 = this.e;
            N4.l item9 = (N4.l) handler;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
            N4.P$d item10 = this.j;
            kotlin.jvm.functions.Function1 function12 = this.k;
            R4.j item11 = N4.a.g(item8, item9, recyclerView2, item10, function12);
            com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager lifecycleOwnerManager2 = this.l;
            if (lifecycleOwnerManager2 == null) {
                if (lifecycleOwnerManager2 == null) {
                    return;
                }
                N4.a$t$d item12 = new N4.a$t$d(item11);
                lifecycleOwnerManager2.b((t7.a) item12);
                return;
            }
            N4.a$t$c item13 = new N4.a$t$c(item11);
            lifecycleOwnerManager2.a((t7.a) item13);
            if (lifecycleOwnerManager2 == null) {
                return;
            }
            N4.a$t$d item14 = new N4.a$t$d(item11);
            lifecycleOwnerManager2.b((t7.a) item14);
            return;
        }
        N4.a item15 = this.e;
        N4.m item16 = (N4.m) handler;
        androidx.recyclerview.widget.RecyclerView recyclerView3 = this.i;
        N4.P$d item17 = this.j;
        kotlin.jvm.functions.Function1 function13 = this.k;
        R4.k item18 = N4.a.h(item15, item16, recyclerView3, item17, function13);
        com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager lifecycleOwnerManager3 = this.l;
        if (lifecycleOwnerManager3 == null) {
            if (lifecycleOwnerManager3 == null) {
                return;
            }
            N4.a$t$b item19 = new N4.a$t$b(item18);
            lifecycleOwnerManager3.b((t7.a) item19);
            return;
        }
        N4.a$t$a item20 = new N4.a$t$a(item18);
        lifecycleOwnerManager3.a((t7.a) item20);
        if (lifecycleOwnerManager3 == null) {
            return;
        }
        N4.a$t$b item21 = new N4.a$t$b(item18);
        lifecycleOwnerManager3.b((t7.a) item21);
    }

    public Object invoke(Object object) {
        N4.a0 item = (N4.a0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
