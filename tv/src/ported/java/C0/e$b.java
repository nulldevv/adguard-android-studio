package C0;

/** OutboundProxyManagerImpl.kt */
public final class e$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public e$b(Object object) {
        super(1, object, C0.e.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        h.d$e item = (h.d$e) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(h.d$e p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        C0.e item = (C0.e) object;
        C0.e.Y1(item, p0);
    }
}
