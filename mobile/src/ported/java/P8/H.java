package P8;

/** CoroutineScope.kt */
public final class H {
    private H() {}

    public static final P8.G a(j7.g item) {
        P8.n0$b item2 = P8.n0.d;
        j7.g$b item3 = item.get((j7.g$c) item2);
        if (item3 == null) {
            P8.u item4 = P8.r0.b((P8.n0) null, 1, (Object) null);
            j7.g item5 = item.plus((j7.g) item4);
            U8.f item6 = new U8.f(item5);
            return item6;
        }
        U8.f item7 = new U8.f(item);
        return item7;
    }

    public static final Object b(kotlin.jvm.functions.Function2 function2, j7.d item) {
        j7.g item2 = item.getContext();
        U8.B item3 = new U8.B(item2, item);
        Object object = V8.b.c(item3, (Object) item3, function2);
        Object object2 = k7.b.d();
        if (object != object2) {
            return object;
        }
        l7.h.c(item);
        return object;
    }
}
