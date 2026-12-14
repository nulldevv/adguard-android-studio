package lowered.U8;

/** U8.v */
public final class v {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** a(Ljava/lang/Throwable;Ljava/lang/String;)LU8/w; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    throw (Throwable) arg1;
                case 2:
                    api.U8.v.d();
                    arg1 = api.e7.d.$allocate();
                    ((api.e7.d) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)LU8/w; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = arg3 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    arg1 = api.U8.v.a(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** c(LP8/x0;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.P8.x0) arg1).N();
        iA0 = (arg1 instanceof api.U8.w ? 1 : 0);
        return iA0;
    }

    /** d()Ljava/lang/Void; */
    public static Object d() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. \'kotlinx-coroutines-android\' and ensure it has the same version as \'kotlinx-coroutines-core\'";
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** e(LU8/t;Ljava/util/List;)LP8/x0; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.U8.t) arg1).b(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    arg1 = ((api.U8.t) arg1).a();
                    arg1 = api.U8.v.a(arg2, arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
