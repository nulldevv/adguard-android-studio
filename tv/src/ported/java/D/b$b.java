package D;

/** PermissionsProvider.kt */
public final class b$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$b(Object object) {
        super(1, object, D.b.class, "onAppsChanged", "onAppsChanged(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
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
        D.b item = (D.b) object;
        D.b.g(item, p0);
    }
}
