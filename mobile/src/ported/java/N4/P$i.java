package N4;

/** RecyclerAdapter.kt */
public final class P$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.P e;

    public P$i(N4.P item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(N4.e0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        N4.P item = this.e;
        N4.b item2 = N4.P.b(item);
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        C5.c item3 = it.c();
        Object object = item3.a();
        N4.P item4 = this.e;
        N4.b item5 = N4.P.b(item4);
        if (object != item5) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        N4.e0 item = (N4.e0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
