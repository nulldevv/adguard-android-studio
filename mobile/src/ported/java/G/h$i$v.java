package G;

/** FilteringLogEvents.kt */
public final class h$i$v extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$v e;

    static {
        G.h$i$v item = new G.h$i$v();
        e = item;
    }

    public h$i$v() {
        super(1);
    }

    public final com.adguard.filter.NativeFilterRule a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        G.h$i$v$a item = G.h$i$v$a.e;
        Object object = arrayView.j((kotlin.jvm.functions.Function1) item);
        return (com.adguard.filter.NativeFilterRule) object;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        com.adguard.filter.NativeFilterRule nativeFilterRule = this.a(item);
        return nativeFilterRule;
    }
}
