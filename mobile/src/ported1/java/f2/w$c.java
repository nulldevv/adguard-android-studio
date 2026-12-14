package f2;

/** OpenedTabsFragment.kt */
public final class w$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.w e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public w$c(f2.w item, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = item;
        this.i = recyclerView;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        f2.w item = this.e;
        N4.Q item2 = f2.w.D(item);
        if (item2 == null) {
            f2.w item3 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
            N4.Q item4 = f2.w.G(item3, recyclerView, it);
            f2.w.F(item3, item4);
            return;
        }
        f2.w item5 = this.e;
        N4.Q item6 = f2.w.D(item5);
        if (item6 == null) {
            return;
        }
        item6.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
