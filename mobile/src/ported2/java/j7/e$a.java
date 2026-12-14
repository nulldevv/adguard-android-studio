package j7;

/** ContinuationInterceptor.kt */
public final class e$a {
    private e$a() {}

    public static j7.g$b a(j7.e item, j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        boolean flag = key instanceof j7.b;
        if (!flag) {
            j7.e$b item2 = j7.e.h;
            if (item2 != key) {
                return null;
            }
            kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return item;
        }
        j7.b item3 = (j7.b) key;
        j7.g$c item4 = ((j7.g$b) item).getKey();
        boolean flag2 = item3.a(item4);
        if (!flag2) {
            return null;
        }
        j7.g$b item5 = item3.b((j7.g$b) item);
        boolean flag3 = item5 instanceof j7.g$b;
        if (!flag3) {
            return null;
        }
        return item5;
    }

    public static j7.g b(j7.e item, j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        boolean flag = key instanceof j7.b;
        if (!flag) {
            j7.e$b item2 = j7.e.h;
            if (item2 != key) {
                return item;
            }
            j7.h item3 = j7.h.e;
            return item3;
        }
        j7.b item4 = (j7.b) key;
        j7.g$c item5 = ((j7.g$b) item).getKey();
        boolean flag2 = item4.a(item5);
        if (!flag2) {
            return item;
        }
        j7.g$b item6 = item4.b((j7.g$b) item);
        if (item6 == null) {
            return item;
        }
        j7.h item7 = j7.h.e;
        return item7;
    }
}
