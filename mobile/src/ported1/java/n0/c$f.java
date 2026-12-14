package n0;

/** IntegrationManagerImpl.kt */
public final class c$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$f(Object object) {
        super(1, object, n0.c.class, "onMegazordDisconnected", "onMegazordDisconnected(Lcom/adguard/kit/integration/MegazordDisconnected;)V", 0);
    }

    public final void b(e3.f p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        n0.c item = (n0.c) object;
        n0.c.Cb(item, p0);
    }

    public Object invoke(Object object) {
        e3.f item = (e3.f) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
