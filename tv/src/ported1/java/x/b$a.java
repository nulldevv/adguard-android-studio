package x;

/** AdGuardEventsPropertiesProvider.kt */
public final class b$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, x.b.class, "onActualAccountStateEvent", "onActualAccountStateEvent(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
    }

    public Object invoke(Object object) {
        H0.j item = (H0.j) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(H0.j p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        x.b item = (x.b) object;
        x.b.d(item, p0);
    }
}
