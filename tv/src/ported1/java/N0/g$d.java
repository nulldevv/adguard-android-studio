package N0;

/** ProtectionManager.kt */
public final class g$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public g$d(Object object) {
        super(1, object, N0.g.class, "onInternetConnectivityChanged", "onInternetConnectivityChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
    }

    public Object invoke(Object object) {
        I2.g item = (I2.g) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(I2.g p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        N0.g item = (N0.g) object;
        N0.g.K(item, p0);
    }
}
