package T0;

/** ProtectionManager.kt */
public final class g$X extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.service.vpn.b e;
    public final T0.g i;

    public g$X(com.adguard.android.service.vpn.b item, T0.g item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.service.vpn.b item = this.e;
        com.adguard.android.service.vpn.b$a item2 = item.a();
        int[] array = T0.g$X$a.a;
        int value = ((Enum) item2).ordinal();
        int value2 = array[value];
        if (value2 != 1) {
            return;
        }
        C3.a item3 = T0.g.v();
        item3.info("Receive `Vpn revoked by system`, start pausing protection");
        T0.g item4 = this.i;
        T0.i$b item5 = T0.i$b.VpnServiceRevoked;
        T0.g.N(item4, item5);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
