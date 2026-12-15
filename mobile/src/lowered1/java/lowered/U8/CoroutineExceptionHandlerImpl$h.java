package lowered.U8;

/** CoroutineExceptionHandlerImpl.common.kt (U8.h) */
public final class CoroutineExceptionHandlerImpl$h {

    /** a(Lj7/g;Ljava/lang/Throwable;)V */
    public static void a(Object context, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.CoroutineExceptionHandlerImpl$g.a();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.P8.CoroutineExceptionHandler$E.class);
                case 3:
                    try {
                        ((api.P8.CoroutineExceptionHandler$E) o1).R(context, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o1 = caughtError;
                    o1 = api.P8.CoroutineExceptionHandler$F.b(arg2, o1);
                    api.U8.CoroutineExceptionHandlerImpl$g.b(o1);
                    block = 1; continue;
                case 6:
                    try {
                        o0 = api.U8.CoroutineExceptionHandlerImpl$i.$allocate();
                        ((api.U8.CoroutineExceptionHandlerImpl$i) o0).$init(context);
                        api.e7.Exceptions$a.a(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    api.U8.CoroutineExceptionHandlerImpl$g.b(arg2);
                    return;
            }
        }
    }
}
