package G2;

/** DownloadProvider.kt */
public final class a$a$b$g extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final G2.a$a$b$g e;

    static {
        G2.a$a$b$g item = new G2.a$a$b$g();
        e = item;
    }

    public a$a$b$g() {
        super(2, G2.b.class, "onProgress", "onProgress(I)V", 0);
    }

    public Object invoke(Object object, Object object2) {
        G2.b item = (G2.b) object;
        Number number = (Number) object2;
        int value = number.intValue();
        this.t(item, value);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(G2.b p0, int value) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        p0.a(value);
    }
}
