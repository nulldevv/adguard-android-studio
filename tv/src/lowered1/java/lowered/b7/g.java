package lowered.b7;

/** b7.g */
public abstract class g {
    /** Lb7/g; */
    public static Object a;

    /** a(Lh7/l;LR6/l;)V */
    public abstract void a(Object arg1, Object arg2);

    /** b(Lh7/n;LR6/V;)V */
    public abstract void b(Object arg1, Object arg2);

    /** c(Lh7/q;LR6/a0;)V */
    public abstract void c(Object arg1, Object arg2);

    /** d(Lq7/c;)LR6/e; */
    public abstract Object d(Object arg1);

    /** e(Lh7/g;LR6/e;)V */
    public abstract void e(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.b7.g$a.$allocate();
        ((api.b7.g$a) o0).$init();
        api.b7.g.a = o0;
        return;
    }
}
