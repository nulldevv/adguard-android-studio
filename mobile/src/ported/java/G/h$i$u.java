package G;

/** FilteringLogEvents.kt */
public final class h$i$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$u e;

    static {
        G.h$i$u item = new G.h$i$u();
        e = item;
    }

    public h$i$u() {
        super(1);
    }

    public final com.adguard.filter.NativeFilterRule a(c4.a ruleView) {
        kotlin.jvm.internal.p.g((Object) ruleView, "ruleView");
        G.h$i item = G.h.e;
        return G.h$i.b(item, ruleView);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        com.adguard.filter.NativeFilterRule nativeFilterRule = this.a(item);
        return nativeFilterRule;
    }
}
