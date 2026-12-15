package lowered.b7;

/** SignaturePropagator.java (b7.j) */
public abstract class SignaturePropagator {
    /** Lb7/j; */
    public static Object a;

    /** a(LR6/b;Ljava/util/List;)V */
    public abstract void a(Object arg1, Object arg2);

    /** b(Lh7/r;LR6/e;LI7/G;LI7/G;Ljava/util/List;Ljava/util/List;)Lb7/j$b; */
    public abstract Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.b7.SignaturePropagator$a.$allocate();
        ((api.b7.SignaturePropagator$a) o0).$init();
        api.b7.SignaturePropagator.a = o0;
        return;
    }
}
