package H;

/** FirewallManagerImpl.kt */
public final class y$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public y$a(Object object) {
        super(1, object, H.y.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public final void b(T0.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        H.y item = (H.y) object;
        H.y.Db(item, p0);
    }

    public Object invoke(Object object) {
        T0.i item = (T0.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
