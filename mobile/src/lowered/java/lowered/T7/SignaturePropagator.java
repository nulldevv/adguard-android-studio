package lowered.T7;

/** SignaturePropagator.java (T7.j) */
public abstract class SignaturePropagator {
    /** LT7/j; */
    public static Object a;

    /** a(LJ7/b;Ljava/util/List;)V */
    public abstract void a(Object arg1, Object arg2);

    /** b(LZ7/r;LJ7/e;LA8/G;LA8/G;Ljava/util/List;Ljava/util/List;)LT7/j$b; */
    public abstract Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.T7.SignaturePropagator$a.$allocate();
        ((api.T7.SignaturePropagator$a) o0).$init();
        api.T7.SignaturePropagator.a = o0;
        return;
    }
}
