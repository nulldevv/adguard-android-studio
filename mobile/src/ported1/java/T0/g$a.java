package T0;

/** ProtectionManager.kt */
public final class g$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public g$a(Object object) {
        super(1, object, T0.g.class, "onVpnStatusChanged", "onVpnStatusChanged(Lcom/adguard/android/service/vpn/StateInfo;)V", 0);
    }

    public final void b(com.adguard.android.service.vpn.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        T0.g item = (T0.g) object;
        T0.g.M(item, p0);
    }

    public Object invoke(Object object) {
        com.adguard.android.service.vpn.b item = (com.adguard.android.service.vpn.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
