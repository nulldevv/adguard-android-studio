package T0;

/** ProtectionManager.kt */
public final class g$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public g$d(Object object) {
        super(1, object, T0.g.class, "onInternetConnectivityChanged", "onInternetConnectivityChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
    }

    public final void b(F3.g p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        T0.g item = (T0.g) object;
        T0.g.K(item, p0);
    }

    public Object invoke(Object object) {
        F3.g item = (F3.g) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
