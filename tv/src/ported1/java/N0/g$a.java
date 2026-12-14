package N0;

/** ProtectionManager.kt */
public final class g$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public g$a(Object object) {
        super(1, object, N0.g.class, "onVpnStatusChanged", "onVpnStatusChanged(Lcom/adguard/android/service/vpn/StateInfo;)V", 0);
    }

    public Object invoke(Object object) {
        com.adguard.android.service.vpn.b item = (com.adguard.android.service.vpn.b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(com.adguard.android.service.vpn.b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        N0.g item = (N0.g) object;
        N0.g.M(item, p0);
    }
}
