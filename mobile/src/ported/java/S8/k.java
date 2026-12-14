package S8;

/** Distinct.kt */
public final class k {
    public static final kotlin.jvm.functions.Function1 a;
    public static final kotlin.jvm.functions.Function2 b;

    private k() {}

    static {
        S8.k$b item = S8.k$b.e;
        a = item;
        S8.k$a item2 = S8.k$a.e;
        b = item2;
    }

    public static final S8.e a(S8.e item) {
        boolean flag = item instanceof S8.w;
        if (!flag) {
            kotlin.jvm.functions.Function1 function1 = S8.k.a;
            kotlin.jvm.functions.Function2 function2 = S8.k.b;
            return S8.k.b(item, function1, function2);
        }
        return item;
    }

    public static final S8.e b(S8.e item, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        boolean flag = item instanceof S8.d;
        if (!flag) {
            S8.d item2 = new S8.d(item, function1, function2);
            return item2;
        }
        S8.d item3 = (S8.d) item;
        kotlin.jvm.functions.Function1 function12 = item3.i;
        if (function12 != function1) {
            S8.d item4 = new S8.d(item, function1, function2);
            return item4;
        }
        kotlin.jvm.functions.Function2 function22 = item3.j;
        if (function22 != function2) {
            S8.d item5 = new S8.d(item, function1, function2);
            return item5;
        }
        return item;
    }
}
