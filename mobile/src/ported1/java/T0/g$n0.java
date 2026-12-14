package T0;

/** ProtectionManager.kt */
public final class g$n0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$n0(T0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        G5.e item = G5.e.n;
        boolean flag = item.J();
        if (!flag) {
            com.adguard.android.service.vpn.LocalVpnService$a item2 = com.adguard.android.service.vpn.LocalVpnService.G;
            T0.g item3 = this.e;
            android.content.Context context = T0.g.p(item3);
            boolean flag2 = item2.o(context);
            if (!flag2) {
                C3.a item4 = T0.g.v();
                item4.debug("VPN Service cannot be prepared, looks like VPN profile has been removed");
                T0.g item5 = this.e;
                T0.i$b item6 = T0.i$b.VpnProfileRemoved;
                T0.g.e(item5, item6);
                return;
            }
            C3.a item7 = T0.g.v();
            item7.debug("No active third-party VPN network interface detected, let\'s recover the protection");
            T0.g item8 = this.e;
            T0.h$a.a((T0.h) item8, (C5.c) null, 1, (Object) null);
            return;
        }
        C3.a item9 = T0.g.v();
        item9.debug("Third-party VPN network interface is still up, let\'s try the auto-recovering a little bit later");
        T0.g item10 = this.e;
        Y0.c item11 = T0.g.y(item10);
        long value = item11.h1();
        T0.g.T(item10, value);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
