package N0;

/** ProtectionManager.kt */
public final class g$m0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$m0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i item2 = N0.g.C(item);
        N0.i$b item3 = item2.c();
        N0.i$b item4 = N0.i$b.VpnServiceRevoked;
        if (item3 != item4) {
            N0.g item5 = this.e;
            if (0 != 0) {
                return Boolean.valueOf(false);
            }
            F2.a item6 = N0.g.v();
            N0.i item7 = N0.g.C(item5);
            N0.i$b item8 = item7.c();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Pause reason is \'");
            stringBuilder.append((Object) item8);
            stringBuilder.append("\', no needs to schedule VPN state check");
            String text = stringBuilder.toString();
            item6.debug(text);
            return Boolean.valueOf(false);
        }
        N0.g item9 = this.e;
        if (1 != 0) {
            return Boolean.valueOf(true);
        }
        F2.a item10 = N0.g.v();
        N0.i item11 = N0.g.C(item9);
        N0.i$b item12 = item11.c();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Pause reason is \'");
        stringBuilder2.append((Object) item12);
        stringBuilder2.append("\', no needs to schedule VPN state check");
        String text2 = stringBuilder2.toString();
        item10.debug(text2);
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
