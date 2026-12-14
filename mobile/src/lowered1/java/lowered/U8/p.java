package lowered.U8;

/** U8.p */
public final class p {
    /** Ljava/lang/Object; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.U8.F.$allocate();
        o1 = "CONDITION_FALSE";
        ((api.U8.F) o0).$init(o1);
        api.U8.p.a = o0;
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.U8.p.a;
        return o0;
    }

    /** b(Ljava/lang/Object;)LU8/q; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.U8.z ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.U8.z.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.U8.z) o0).a;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.U8.q.class);
                case 6:
                    return o0;
            }
        }
    }
}
