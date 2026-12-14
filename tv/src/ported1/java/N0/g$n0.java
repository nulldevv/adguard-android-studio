package N0;

/** ProtectionManager.kt */
public final class g$n0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$n0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        C4.e item = C4.e.n;
        boolean flag = item.D();
        if (!flag) {
            com.adguard.android.service.vpn.LocalVpnService$a item2 = com.adguard.android.service.vpn.LocalVpnService.G;
            N0.g item3 = this.e;
            android.content.Context context = N0.g.p(item3);
            boolean flag2 = item2.o(context);
            if (!flag2) {
                F2.a item4 = N0.g.v();
                item4.debug("VPN Service cannot be prepared, looks like VPN profile has been removed");
                N0.g item5 = this.e;
                N0.i$b item6 = N0.i$b.VpnProfileRemoved;
                N0.g.e(item5, item6);
                return;
            }
            F2.a item7 = N0.g.v();
            item7.debug("No active third-party VPN network interface detected, let\'s recover the protection");
            N0.g item8 = this.e;
            N0.h$a.a((N0.h) item8, (y4.c) null, 1, (Object) null);
            return;
        }
        F2.a item9 = N0.g.v();
        item9.debug("Third-party VPN network interface is still up, let\'s try the auto-recovering a little bit later");
        N0.g item10 = this.e;
        S0.a item11 = N0.g.y(item10);
        long value = item11.C();
        N0.g.T(item10, value);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
