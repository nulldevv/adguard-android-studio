package N0;

/** ProtectionManager.kt */
public final class g$H0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$H0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.a item2 = N0.g.o(item);
        if (item2 != null) {
            N0.g item3 = this.e;
            boolean flag = N0.g.Z(item3, item2);
            N0.g item4 = this.e;
            if (flag) {
                return Boolean.valueOf(flag);
            }
            N0.i$b item5 = N0.i$b.ProxyServerNotStarted;
            N0.g.e(item4, item5);
            return Boolean.valueOf(flag);
        }
        N0.g item6 = this.e;
        N0.i$b item7 = N0.i$b.ConfigurationIsNull;
        N0.g.e(item6, item7);
        return Boolean.FALSE;
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
