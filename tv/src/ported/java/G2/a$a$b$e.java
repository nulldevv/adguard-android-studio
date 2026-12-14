package G2;

/** DownloadProvider.kt */
public final class a$a$b$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a$b$e(Object object) {
        super(1, object, F2.n.class, "debug", "debug(Ljava/lang/String;)V", 0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.t(text);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(String p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        F2.n item = (F2.n) object;
        item.debug(p0);
    }
}
