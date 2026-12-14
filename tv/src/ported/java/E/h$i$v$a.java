package E;

/** FilteringLogEvents.kt */
public final class h$i$v$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$v$a e;

    static {
        E.h$i$v$a item = new E.h$i$v$a();
        e = item;
    }

    public h$i$v$a() {
        super(1);
    }

    public final com.adguard.filter.NativeFilterRule a(f3.a ruleView) {
        kotlin.jvm.internal.p.f((Object) ruleView, "ruleView");
        E.h$i item = E.h.e;
        return E.h$i.b(item, ruleView);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        com.adguard.filter.NativeFilterRule nativeFilterRule = this.a(item);
        return nativeFilterRule;
    }
}
