package lowered.f5;

/** f5.b$a */
public final class b$a {
    /** Lf5/b$b; */
    public Object c;

    /** <init>(Ln5/a;Ljava/lang/Class;Lf5/b$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        ((api.f5.b$a) self).c = arg3;
        iA3 = 0;
        arg3 = null;
        ((api.f5.b) self).$init(arg1, arg2, arg3);
        return;
    }

    /** d(Lf5/q;LX4/y;)LX4/g; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.f5.b$a) self).c;
        arg1 = ((api.f5.b$b) o0).a(arg1, arg2);
        return arg1;
    }
}
