package D3;

/** DownloadProvider.kt */
public final class a$a$b$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final D3.a$a$b$c e;

    static {
        D3.a$a$b$c item = new D3.a$a$b$c();
        e = item;
    }

    public a$a$b$c() {
        super(2, D3.b.class, "onStateChanged", "onStateChanged(Lcom/adguard/mobile/multikit/common/net/http/Download$State;)V", 0);
    }

    public final void b(D3.b p0, P3.f p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        p0.b(p1);
    }

    public Object invoke(Object object, Object object2) {
        D3.b item = (D3.b) object;
        P3.f item2 = (P3.f) object2;
        this.b(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
