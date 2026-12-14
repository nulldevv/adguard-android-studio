package D3;

/** DownloadProvider.kt */
public final class a$a$b$g extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final D3.a$a$b$g e;

    static {
        D3.a$a$b$g item = new D3.a$a$b$g();
        e = item;
    }

    public a$a$b$g() {
        super(2, D3.b.class, "onProgress", "onProgress(I)V", 0);
    }

    public final void b(D3.b p0, int value) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        p0.a(value);
    }

    public Object invoke(Object object, Object object2) {
        D3.b item = (D3.b) object;
        Number number = (Number) object2;
        int value = number.intValue();
        this.b(item, value);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
