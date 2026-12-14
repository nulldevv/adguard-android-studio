package Q1;

/** AssistantWebsiteTabFragment.kt */
public final class p$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final Q1.p i;

    public p$e(java.util.List list, Q1.p item) {
        super(1);
        this.e = list;
        this.i = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        Q1.p$e$a item2 = Q1.p$e$a.e;
        ((N4.a) item).N((kotlin.jvm.functions.Function1) item2);
        java.util.List list = this.e;
        Q1.p item3 = this.i;
        Q1.p$e$b item4 = new Q1.p$e$b(list, item, item3);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
