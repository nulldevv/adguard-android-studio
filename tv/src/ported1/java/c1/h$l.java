package c1;

/** RoutingManager.kt */
public final class h$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final c1.h$l e;

    static {
        c1.h$l item = new c1.h$l();
        e = item;
    }

    public h$l() {
        super(1);
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        F2.n item = c1.h.d();
        item.info(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
