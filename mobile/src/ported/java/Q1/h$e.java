package Q1;

/** AssistantAppTabFragment.kt */
public final class h$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final Q1.h i;

    public h$e(java.util.List list, Q1.h item) {
        super(1);
        this.e = list;
        this.i = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        Q1.h$e$a item2 = Q1.h$e$a.e;
        ((N4.a) item).N((kotlin.jvm.functions.Function1) item2);
        java.util.List list = this.e;
        Q1.h item3 = this.i;
        Q1.h$e$b item4 = new Q1.h$e$b(list, item, item3);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
