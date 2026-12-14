package lowered.P8;

/** P8.F */
public final class F {

    /** a(Lj7/g;Ljava/lang/Throwable;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.P8.E.c;
                        o0 = ((api.j7.g) arg1).get(o0);
                        o0 = bridge.Runtime.cast(o0, api.P8.E.class);
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        ((api.P8.E) o0).R(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    api.U8.h.a(arg1, arg2);
                    return;
                case 5:
                    arg2 = api.P8.F.b(arg2, o0);
                    api.U8.h.a(arg1, arg2);
                    return;
            }
        }
    }

    /** b(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Exception while trying to handle coroutine exception";
                    ((api.java.lang.RuntimeException) o0).$init(o1, arg2);
                    api.e7.a.a(o0, arg1);
                    return o0;
            }
        }
    }
}
