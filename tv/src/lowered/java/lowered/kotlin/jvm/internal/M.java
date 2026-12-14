package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.M */
public final class M {
    /** Lkotlin/jvm/internal/M$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlin.jvm.internal.M$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlin.jvm.internal.M$a) o0).$init(o1);
        api.kotlin.jvm.internal.M.e = o0;
        return;
    }
}
