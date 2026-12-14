package lowered.T7;

/** T7.g */
public abstract class g {
    /** LT7/g; */
    public static Object a;

    /** a(LZ7/l;LJ7/l;)V */
    public abstract void a(Object arg1, Object arg2);

    /** b(Li8/c;)LJ7/e; */
    public abstract Object b(Object arg1);

    /** c(LZ7/g;LJ7/e;)V */
    public abstract void c(Object arg1, Object arg2);

    /** d(LZ7/q;LJ7/a0;)V */
    public abstract void d(Object arg1, Object arg2);

    /** e(LZ7/n;LJ7/V;)V */
    public abstract void e(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.T7.g$a.$allocate();
        ((api.T7.g$a) o0).$init();
        api.T7.g.a = o0;
        return;
    }
}
