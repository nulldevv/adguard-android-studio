package i1;

/** RoutingManager.kt */
public final class h$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public h$f(Object object) {
        super(1, object, i1.h.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
    }

    public final void b(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        i1.h item = (i1.h) object;
        i1.h.e(item, p0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.b(text);
        e7.E item = e7.E.a;
        return item;
    }
}
