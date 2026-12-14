package H0;

/** PlusState.kt */
public final class i$l$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H0.i$l$d e;

    public i$l$d$a(H0.i$l$d item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b serializedJsonView) {
        kotlin.jvm.internal.p.f((Object) serializedJsonView, "serializedJsonView");
        H0.i$l$d item = this.e;
        java.util.Date date = item.a();
        long value = date.getTime();
        Long item2 = Long.valueOf(value);
        serializedJsonView.c("date", item2);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
