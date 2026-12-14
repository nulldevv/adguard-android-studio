package j7;

/** CoroutineContext.kt */
public final class g$a {
    private g$a() {}

    public static j7.g a(j7.g item, j7.g context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        j7.h item2 = j7.h.e;
        if (context != item2) {
            j7.g$a$a item3 = j7.g$a$a.e;
            Object object = context.fold((Object) item, (kotlin.jvm.functions.Function2) item3);
            return (j7.g) object;
        }
        return item;
    }
}
