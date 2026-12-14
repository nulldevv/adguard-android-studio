package N0;

/** PlusState.kt */
public final class k$l$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.k$l$d e;

    public k$l$d$a(N0.k$l$d item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b serializedJsonView) {
        kotlin.jvm.internal.p.g((Object) serializedJsonView, "serializedJsonView");
        N0.k$l$d item = this.e;
        java.util.Date date = item.a();
        long value = date.getTime();
        Long item2 = Long.valueOf(value);
        serializedJsonView.f("date", item2);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
