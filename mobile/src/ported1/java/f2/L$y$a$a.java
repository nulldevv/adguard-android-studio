package f2;

/** TabFragment.kt */
public final class L$y$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final String i;
    public final f2.L j;
    public final y4.b k;

    public L$y$a$a(java.util.List list, String text, f2.L item, y4.b item2) {
        super(1);
        this.e = list;
        this.i = text;
        this.j = item;
        this.k = item2;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        java.util.List list = this.e;
        String text = this.i;
        f2.L item2 = this.j;
        y4.b item3 = this.k;
        f2.L$y$a$a$a item4 = new f2.L$y$a$a$a(list, text, item2, item3);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item4);
        f2.L$y$a$a$b item5 = f2.L$y$a$a$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
