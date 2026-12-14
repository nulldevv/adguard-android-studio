package lowered.j6;

/** j6.b$a */
public final class b$a {
    /** Lj6/b$b; */
    public Object c;

    /** <init>(Lr6/a;Ljava/lang/Class;Lj6/b$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        ((api.j6.b$a) self).c = arg3;
        iA3 = 0;
        arg3 = null;
        ((api.j6.b) self).$init(arg1, arg2, arg3);
        return;
    }

    /** d(Lj6/q;Lb6/y;)Lb6/g; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.b$a) self).c;
        arg1 = ((api.j6.b$b) o0).a(arg1, arg2);
        return arg1;
    }
}
