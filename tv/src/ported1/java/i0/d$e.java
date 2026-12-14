package i0;

/** IntegrationManagerImpl.kt */
public final class d$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$e(Object object) {
        super(1, object, i0.d.class, "onPackageEventReceived", "onPackageEventReceived(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
    }

    public Object invoke(Object object) {
        l1.d$b item = (l1.d$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(l1.d$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        i0.d item = (i0.d) object;
        i0.d.m2(item, p0);
    }
}
