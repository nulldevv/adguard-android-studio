package r2;

/** Flow.kt */
public final class e$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public e$e(Object object) {
        super(2, object, F2.n.class, "error", "error(Ljava/lang/String;Ljava/lang/Throwable;)V", 0);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        Throwable throwable = (Throwable) object2;
        this.t(text, throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(String p0, Throwable throwable) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        F2.n item = (F2.n) object;
        item.error(p0, throwable);
    }
}
