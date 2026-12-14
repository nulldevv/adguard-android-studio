package N0;

/** ProtectionManager.kt */
public final class g$b0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final N0.i$b i;

    public g$b0(N0.g item, N0.i$b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        W2.c item = W2.c.a;
        N0.g item2 = this.e;
        android.content.Context context = N0.g.p(item2);
        java.util.List list = item.c(context);
        boolean flag = ((java.util.Collection) list).isEmpty();
        boolean flag2 = (flag ^ true);
        N0.g item3 = this.e;
        N0.i$b item4 = this.i;
        if (flag2) {
            return Boolean.valueOf(flag2);
        }
        F2.a item5 = N0.g.v();
        item5.info("No third-party VPN apps detected, let\'s stop the protection");
        N0.g.e(item3, item4);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
