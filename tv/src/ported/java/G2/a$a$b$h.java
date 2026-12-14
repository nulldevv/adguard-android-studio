package G2;

/** DownloadProvider.kt */
public final class a$a$b$h extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final G2.a$a$b$h e;

    static {
        G2.a$a$b$h item = new G2.a$a$b$h();
        e = item;
    }

    public a$a$b$h() {
        super(2, G2.b.class, "onStateChanged", "onStateChanged(Lcom/adguard/mobile/multikit/common/net/http/Download$State;)V", 0);
    }

    public Object invoke(Object object, Object object2) {
        G2.b item = (G2.b) object;
        S2.f item2 = (S2.f) object2;
        this.t(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }

    public final void t(G2.b p0, S2.f p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        p0.b(p1);
    }
}
