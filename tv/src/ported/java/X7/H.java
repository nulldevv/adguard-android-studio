package X7;

/** CoroutineScope.kt */
public final class H {
    private H() {}

    public static final X7.G a(r6.g item) {
        X7.n0$b item2 = X7.n0.d;
        r6.g$b item3 = item.get((r6.g$c) item2);
        if (item3 == null) {
            X7.u item4 = X7.r0.b((X7.n0) null, 1, (Object) null);
            r6.g item5 = item.plus((r6.g) item4);
            c8.f item6 = new c8.f(item5);
            return item6;
        }
        c8.f item7 = new c8.f(item);
        return item7;
    }

    public static final Object b(kotlin.jvm.functions.Function2 function2, r6.d item) {
        r6.g item2 = item.getContext();
        c8.B item3 = new c8.B(item2, item);
        Object object = d8.b.c(item3, (Object) item3, function2);
        Object object2 = s6.b.d();
        if (object != object2) {
            return object;
        }
        t6.h.c(item);
        return object;
    }
}
