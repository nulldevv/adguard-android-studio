package n0;

/** IntegrationManagerImpl.kt */
public final class c$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$e(Object object) {
        super(1, object, n0.c.class, "onPackageEventReceived", "onPackageEventReceived(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
    }

    public final void b(u1.d$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        n0.c item = (n0.c) object;
        n0.c.Db(item, p0);
    }

    public Object invoke(Object object) {
        u1.d$b item = (u1.d$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
