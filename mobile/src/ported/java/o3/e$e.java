package o3;

/** Flow.kt */
public final class e$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public e$e(Object object) {
        super(2, object, C3.n.class, "error", "error(Ljava/lang/String;Ljava/lang/Throwable;)V", 0);
    }

    public final void b(String p0, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        C3.n item = (C3.n) object;
        item.error(p0, throwable);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        Throwable throwable = (Throwable) object2;
        this.b(text, throwable);
        e7.E item = e7.E.a;
        return item;
    }
}
