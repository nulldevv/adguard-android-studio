package r6;

/** CoroutineContext.kt */
public final class g$a {
    private g$a() {}

    public static r6.g a(r6.g item, r6.g context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        r6.h item2 = r6.h.e;
        if (context != item2) {
            r6.g$a$a item3 = r6.g$a$a.e;
            Object object = context.fold((Object) item, (kotlin.jvm.functions.Function2) item3);
            return (r6.g) object;
        }
        return item;
    }
}
