package r6;

/** CoroutineContext.kt */
public final class g$b$a {
    private g$b$a() {}

    public static Object a(r6.g$b item, Object object, kotlin.jvm.functions.Function2 operation) {
        kotlin.jvm.internal.p.f((Object) operation, "operation");
        return operation.invoke(object, (Object) item);
    }

    public static r6.g$b b(r6.g$b item, r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        r6.g$c item2 = item.getKey();
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) key);
        if (!flag) {
            return null;
        }
        kotlin.jvm.internal.p.d((Object) item, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
        return item;
    }

    public static r6.g c(r6.g$b item, r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        r6.g$c item2 = item.getKey();
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) key);
        if (!flag) {
            return item;
        }
        r6.h item3 = r6.h.e;
        return item3;
    }

    public static r6.g d(r6.g$b item, r6.g context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        return r6.g$a.a((r6.g) item, context);
    }
}
