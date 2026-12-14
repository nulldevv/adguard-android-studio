package N0;

/** PlusState.kt */
public final class k$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N0.k$g$a e;

    static {
        N0.k$g$a item = new N0.k$g$a();
        e = item;
    }

    public k$g$a() {
        super(1);
    }

    public final N0.k$f a(c4.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.p("expirationDate");
        if (text == null) {
            return new N0.k$f((java.util.Date) null);
        }
        N0.k$g item = N0.k$g.e;
        java.util.Date date = N0.k$g.b(item, text);
        return new N0.k$f(date);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        N0.k$f item2 = this.a(item);
        return item2;
    }
}
