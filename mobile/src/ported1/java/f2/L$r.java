package f2;

/** TabFragment.kt */
public final class L$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;
    public final v2.k i;
    public final Integer j;
    public final String k;

    public L$r(f2.L item, v2.k item2, Integer integer, String text) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = integer;
        this.k = text;
    }

    public final void a(M4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popupRecycler");
        f2.L item2 = this.e;
        v2.k item3 = this.i;
        Integer integer = this.j;
        String text = this.k;
        f2.L$r$a item4 = new f2.L$r$a(item2, item3, integer, item, text);
        item.d((kotlin.jvm.functions.Function1) item4);
        f2.L item5 = this.e;
        f2.L$r$b item6 = new f2.L$r$b(item, item5);
        item.c((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        M4.e item = (M4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
