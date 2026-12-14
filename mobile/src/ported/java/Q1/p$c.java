package Q1;

/** AssistantWebsiteTabFragment.kt */
public final class p$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Q1.p e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView j;

    public p$c(Q1.p item, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        super(1);
        this.e = item;
        this.i = recyclerView;
        this.j = animationView;
    }

    public final void a(I2.m$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Q1.p item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        kotlin.jvm.internal.p.f((Object) recyclerView, "$recycler");
        java.util.List list = it.b();
        Q1.p.A(item, recyclerView, list);
        h5.a item2 = h5.a.a;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.j;
        kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
        kotlin.jvm.internal.p.f((Object) recyclerView2, "$recycler");
        h5.a.p(item2, (android.view.View) animationView, (android.view.View) recyclerView2, (t7.a) null, 4, (Object) null);
    }

    public Object invoke(Object object) {
        I2.m$b item = (I2.m$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
