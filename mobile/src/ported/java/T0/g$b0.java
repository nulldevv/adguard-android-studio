package T0;

/** ProtectionManager.kt */
public final class g$b0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;
    public final T0.i$b i;

    public g$b0(T0.g item, T0.i$b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T3.c item = T3.c.a;
        T0.g item2 = this.e;
        android.content.Context context = T0.g.p(item2);
        java.util.List list = item.c(context);
        boolean flag = ((java.util.Collection) list).isEmpty();
        boolean flag2 = (flag ^ true);
        T0.g item3 = this.e;
        T0.i$b item4 = this.i;
        if (flag2) {
            return Boolean.valueOf(flag2);
        }
        C3.a item5 = T0.g.v();
        item5.info("No third-party VPN apps detected, let\'s stop the protection");
        T0.g.e(item3, item4);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
