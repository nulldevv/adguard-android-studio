package Q1;

/** AssistantAppTabFragment.kt */
public final class h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Q1.h e;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView i;
    public final androidx.recyclerview.widget.RecyclerView j;

    public h$c(Q1.h item, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = item;
        this.i = animationView;
        this.j = recyclerView;
    }

    public final void a(I2.m$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.List list = it.a();
        boolean flag = list.isEmpty();
        if (!flag) {
            h5.a item = h5.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.i;
            kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
            androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recycler");
            h5.a.p(item, (android.view.View) animationView, (android.view.View) recyclerView, (t7.a) null, 4, (Object) null);
            Q1.h item2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
            kotlin.jvm.internal.p.f((Object) recyclerView2, "$recycler");
            java.util.List list2 = it.a();
            Q1.h.B(item2, recyclerView2, list2);
            return;
        }
        Q1.h item3 = this.e;
        I2.m item4 = Q1.h.z(item3);
        z.e item5 = z.e.AssistantEmpty;
        ((Z4.m) item3).i((M5.a) item4, (J3.k) item5);
        h5.a item6 = h5.a.a;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = this.i;
        kotlin.jvm.internal.p.f((Object) animationView2, "$preloader");
        androidx.recyclerview.widget.RecyclerView recyclerView3 = this.j;
        kotlin.jvm.internal.p.f((Object) recyclerView3, "$recycler");
        h5.a.p(item6, (android.view.View) animationView2, (android.view.View) recyclerView3, (t7.a) null, 4, (Object) null);
        Q1.h item7 = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView4 = this.j;
        kotlin.jvm.internal.p.f((Object) recyclerView4, "$recycler");
        java.util.List list3 = it.a();
        Q1.h.B(item7, recyclerView4, list3);
    }

    public Object invoke(Object object) {
        I2.m$b item = (I2.m$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
