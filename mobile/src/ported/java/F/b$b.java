package F;

/** PermissionsProvider.kt */
public final class b$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$b(Object object) {
        super(1, object, F.b.class, "onAppsChanged", "onAppsChanged(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
    }

    public final void b(u1.d$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        F.b item = (F.b) object;
        F.b.g(item, p0);
    }

    public Object invoke(Object object) {
        u1.d$b item = (u1.d$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
