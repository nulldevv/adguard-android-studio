package T0;

/** ProtectionManager.kt */
public final class g$H0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$H0(T0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.a item2 = T0.g.o(item);
        if (item2 != null) {
            T0.g item3 = this.e;
            boolean flag = T0.g.Z(item3, item2);
            T0.g item4 = this.e;
            if (flag) {
                return Boolean.valueOf(flag);
            }
            T0.i$b item5 = T0.i$b.ProxyServerNotStarted;
            T0.g.e(item4, item5);
            return Boolean.valueOf(flag);
        }
        T0.g item6 = this.e;
        T0.i$b item7 = T0.i$b.ConfigurationIsNull;
        T0.g.e(item6, item7);
        return Boolean.FALSE;
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
