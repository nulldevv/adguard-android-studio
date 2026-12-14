package f2;

/** TabFragment.kt */
public final class L$x$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;
    public final int i;
    public final int j;

    public L$x$a(f2.L item, int value, int value2) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = value2;
    }

    public final void a(F4.d item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onStart");
        item.c(true);
        f2.L item2 = this.e;
        int value = this.i;
        int value2 = this.j;
        f2.L$x$a$a item3 = new f2.L$x$a$a(item2, value, value2);
        item.b((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        F4.d item = (F4.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
