package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.N */
public final class N {
    /** Lkotlin/jvm/internal/N$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlin.jvm.internal.N$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlin.jvm.internal.N$a) o0).$init(o1);
        api.kotlin.jvm.internal.N.e = o0;
        return;
    }
}
