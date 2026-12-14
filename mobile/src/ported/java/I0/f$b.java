package I0;

/** OutboundProxyManagerImpl.kt */
public final class f$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public f$b(Object object) {
        super(1, object, I0.f.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public final void b(h.d$e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I0.f item = (I0.f) object;
        I0.f.s6(item, p0);
    }

    public Object invoke(Object object) {
        h.d$e item = (h.d$e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
