package lowered.f5;

/** f5.b */
public abstract class b {
    /** Ln5/a; */
    public Object a;
    /** Ljava/lang/Class; */
    public Object b;

    /** d(Lf5/q;LX4/y;)LX4/g; */
    public abstract Object d(Object arg1, Object arg2);

    /** <init>(Ln5/a;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.f5.b) self).a = arg1;
        ((api.f5.b) self).b = arg2;
        return;
    }

    /** <init>(Ln5/a;Ljava/lang/Class;Lf5/b$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f5.b) self).$init(arg1, arg2);
        return;
    }

    /** a(Lf5/b$b;Ln5/a;Ljava/lang/Class;)Lf5/b; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.f5.b$a.$allocate();
        ((api.f5.b$a) o0).$init(arg2, arg3, arg1);
        return o0;
    }

    /** b()Ln5/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f5.b) self).a;
        return o0;
    }

    /** c()Ljava/lang/Class; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f5.b) self).b;
        return o0;
    }
}
