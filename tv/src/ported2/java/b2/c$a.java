package b2;

/** TvAdGuardVpnViewModel.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$a(Object object) {
        super(1, object, b2.c.class, "onIntegrationWorkStateSynchronized", "onIntegrationWorkStateSynchronized(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationWorkStateSynchronizedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        i0.c$b item = (i0.c$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(i0.c$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        b2.c item = (b2.c) object;
        b2.c.d(item, p0);
    }
}
