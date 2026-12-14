package G;

/** FilteringLogEvents.kt */
public final class h$i$A extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final G.h$i$A e;

    static {
        G.h$i$A item = new G.h$i$A();
        e = item;
    }

    public h$i$A() {
        super(2);
    }

    public final void a(c4.b arrayView, com.adguard.filter.NativeFilterRule item) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) item, "item");
        G.h$i$A$a item2 = new G.h$i$A$a(item);
        arrayView.n((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        com.adguard.filter.NativeFilterRule nativeFilterRule = (com.adguard.filter.NativeFilterRule) object2;
        this.a(item, nativeFilterRule);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
