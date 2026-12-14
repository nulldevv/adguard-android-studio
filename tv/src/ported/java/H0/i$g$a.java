package H0;

/** PlusState.kt */
public final class i$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H0.i$g$a e;

    static {
        H0.i$g$a item = new H0.i$g$a();
        e = item;
    }

    public i$g$a() {
        super(1);
    }

    public final H0.i$f a(f3.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        String text = it.o("expirationDate");
        if (text == null) {
            return new H0.i$f((java.util.Date) null);
        }
        H0.i$g item = H0.i$g.e;
        java.util.Date date = H0.i$g.b(item, text);
        return new H0.i$f(date);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        H0.i$f item2 = this.a(item);
        return item2;
    }
}
