package c1;

/** RoutingManager.kt */
public final class h$k extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public h$k(Object object) {
        super(1, object, c1.h.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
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
        c1.h item = (c1.h) object;
        c1.h.e(item, p0);
    }
}
