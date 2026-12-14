package N0;

/** ProtectionManager.kt */
public final class g$X extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.service.vpn.b e;
    public final N0.g i;

    public g$X(com.adguard.android.service.vpn.b item, N0.g item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.service.vpn.b item = this.e;
        com.adguard.android.service.vpn.b$a item2 = item.a();
        int[] array = N0.g$X$a.a;
        int value = ((Enum) item2).ordinal();
        int value2 = array[value];
        if (value2 != 1) {
            return;
        }
        F2.a item3 = N0.g.v();
        item3.info("Receive `Vpn revoked by system`, start pausing protection");
        N0.g item4 = this.i;
        N0.i$b item5 = N0.i$b.VpnServiceRevoked;
        N0.g.N(item4, item5);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
