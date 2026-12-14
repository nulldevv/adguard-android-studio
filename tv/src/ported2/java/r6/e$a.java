package r6;

/** ContinuationInterceptor.kt */
public final class e$a {
    private e$a() {}

    public static r6.g$b a(r6.e item, r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        boolean flag = key instanceof r6.b;
        if (!flag) {
            r6.e$b item2 = r6.e.h;
            if (item2 != key) {
                return null;
            }
            kotlin.jvm.internal.p.d((Object) item, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return item;
        }
        r6.b item3 = (r6.b) key;
        r6.g$c item4 = ((r6.g$b) item).getKey();
        boolean flag2 = item3.a(item4);
        if (!flag2) {
            return null;
        }
        r6.g$b item5 = item3.b((r6.g$b) item);
        boolean flag3 = item5 instanceof r6.g$b;
        if (!flag3) {
            return null;
        }
        return item5;
    }

    public static r6.g b(r6.e item, r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        boolean flag = key instanceof r6.b;
        if (!flag) {
            r6.e$b item2 = r6.e.h;
            if (item2 != key) {
                return item;
            }
            r6.h item3 = r6.h.e;
            return item3;
        }
        r6.b item4 = (r6.b) key;
        r6.g$c item5 = ((r6.g$b) item).getKey();
        boolean flag2 = item4.a(item5);
        if (!flag2) {
            return item;
        }
        r6.g$b item6 = item4.b((r6.g$b) item);
        if (item6 == null) {
            return item;
        }
        r6.h item7 = r6.h.e;
        return item7;
    }
}
