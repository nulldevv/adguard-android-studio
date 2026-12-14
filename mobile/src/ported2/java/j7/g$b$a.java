package j7;

/** CoroutineContext.kt */
public final class g$b$a {
    private g$b$a() {}

    public static Object a(j7.g$b item, Object object, kotlin.jvm.functions.Function2 operation) {
        kotlin.jvm.internal.p.g((Object) operation, "operation");
        return operation.invoke(object, (Object) item);
    }

    public static j7.g$b b(j7.g$b item, j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        j7.g$c item2 = item.getKey();
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) key);
        if (!flag) {
            return null;
        }
        kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
        return item;
    }

    public static j7.g c(j7.g$b item, j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        j7.g$c item2 = item.getKey();
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) key);
        if (!flag) {
            return item;
        }
        j7.h item3 = j7.h.e;
        return item3;
    }

    public static j7.g d(j7.g$b item, j7.g context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        return j7.g$a.a((j7.g) item, context);
    }
}
