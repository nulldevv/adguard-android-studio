package i0;

/** IntegrationManagerImpl.kt */
public final class d$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$f(Object object) {
        super(1, object, i0.d.class, "onMegazordDisconnected", "onMegazordDisconnected(Lcom/adguard/kit/integration/MegazordDisconnected;)V", 0);
    }

    public Object invoke(Object object) {
        j2.f item = (j2.f) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(j2.f p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        i0.d item = (i0.d) object;
        i0.d.l2(item, p0);
    }
}
