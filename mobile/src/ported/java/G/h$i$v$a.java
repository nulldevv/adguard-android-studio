package G;

/** FilteringLogEvents.kt */
public final class h$i$v$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$v$a e;

    static {
        G.h$i$v$a item = new G.h$i$v$a();
        e = item;
    }

    public h$i$v$a() {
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
