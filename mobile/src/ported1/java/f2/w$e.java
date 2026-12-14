package f2;

/** OpenedTabsFragment.kt */
public final class w$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final f2.w i;

    public w$e(C5.b item, f2.w item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        f2.w item3 = this.i;
        f2.w$e$a item4 = new f2.w$e$a(item2, item3);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item4);
        f2.w$e$b item5 = f2.w$e$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
