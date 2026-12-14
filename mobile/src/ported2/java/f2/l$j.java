package f2;

/** BrowserSearchClearableFragment.kt */
public final class l$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final f2.l i;

    public l$j(C5.b item, f2.l item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        f2.l item3 = this.i;
        f2.l$j$a item4 = new f2.l$j$a(item2, item3);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item4);
        f2.l$j$b item5 = f2.l$j$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
