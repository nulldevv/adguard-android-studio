package lowered.e7;

/** e7.p */
public final class p {

    /** a(Ljava/lang/Throwable;)Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "exception";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.e7.o$b.$allocate();
        ((api.e7.o$b) o0).$init(arg1);
        return o0;
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.e7.o$b ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.e7.o$b.class);
                    arg1 = ((api.e7.o$b) arg1).e;
                    throw (Throwable) arg1;
            }
        }
    }
}
