package a8;

/** Distinct.kt */
public final class k {
    public static final kotlin.jvm.functions.Function1 a;
    public static final kotlin.jvm.functions.Function2 b;

    private k() {}

    static {
        a8.k$b item = a8.k$b.e;
        a = item;
        a8.k$a item2 = a8.k$a.e;
        b = item2;
    }

    public static final a8.e a(a8.e item) {
        boolean flag = item instanceof a8.w;
        if (!flag) {
            kotlin.jvm.functions.Function1 function1 = a8.k.a;
            kotlin.jvm.functions.Function2 function2 = a8.k.b;
            return a8.k.b(item, function1, function2);
        }
        return item;
    }

    public static final a8.e b(a8.e item, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        boolean flag = item instanceof a8.d;
        if (!flag) {
            a8.d item2 = new a8.d(item, function1, function2);
            return item2;
        }
        a8.d item3 = (a8.d) item;
        kotlin.jvm.functions.Function1 function12 = item3.i;
        if (function12 != function1) {
            a8.d item4 = new a8.d(item, function1, function2);
            return item4;
        }
        kotlin.jvm.functions.Function2 function22 = item3.j;
        if (function22 != function2) {
            a8.d item5 = new a8.d(item, function1, function2);
            return item5;
        }
        return item;
    }
}
