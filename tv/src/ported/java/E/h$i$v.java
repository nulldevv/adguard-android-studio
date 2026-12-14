package E;

/** FilteringLogEvents.kt */
public final class h$i$v extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$v e;

    static {
        E.h$i$v item = new E.h$i$v();
        e = item;
    }

    public h$i$v() {
        super(1);
    }

    public final com.adguard.filter.NativeFilterRule a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        E.h$i$v$a item = E.h$i$v$a.e;
        Object object = arrayView.j((kotlin.jvm.functions.Function1) item);
        return (com.adguard.filter.NativeFilterRule) object;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        com.adguard.filter.NativeFilterRule nativeFilterRule = this.a(item);
        return nativeFilterRule;
    }
}
