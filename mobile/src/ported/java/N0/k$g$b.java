package N0;

/** PlusState.kt */
public final class k$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N0.k$g$b e;

    static {
        N0.k$g$b item = new N0.k$g$b();
        e = item;
    }

    public k$g$b() {
        super(1);
    }

    public final N0.k$e a(c4.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.p("licenseKey");
        if (text != null) {
            return new N0.k$e(text);
        }
        return new N0.k$e("");
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        N0.k$e item2 = this.a(item);
        return item2;
    }
}
