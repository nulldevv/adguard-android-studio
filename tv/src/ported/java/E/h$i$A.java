package E;

/** FilteringLogEvents.kt */
public final class h$i$A extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final E.h$i$A e;

    static {
        E.h$i$A item = new E.h$i$A();
        e = item;
    }

    public h$i$A() {
        super(2);
    }

    public final void a(f3.b arrayView, com.adguard.filter.NativeFilterRule item) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) item, "item");
        E.h$i$A$a item2 = new E.h$i$A$a(item);
        arrayView.k((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        com.adguard.filter.NativeFilterRule nativeFilterRule = (com.adguard.filter.NativeFilterRule) object2;
        this.a(item, nativeFilterRule);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
