package lowered.j6;

/** j6.b */
public abstract class b {
    /** Lr6/a; */
    public Object a;
    /** Ljava/lang/Class; */
    public Object b;

    /** d(Lj6/q;Lb6/y;)Lb6/g; */
    public abstract Object d(Object arg1, Object arg2);

    /** <init>(Lr6/a;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.j6.b) self).a = arg1;
        ((api.j6.b) self).b = arg2;
        return;
    }

    /** <init>(Lr6/a;Ljava/lang/Class;Lj6/b$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.j6.b) self).$init(arg1, arg2);
        return;
    }

    /** a(Lj6/b$b;Lr6/a;Ljava/lang/Class;)Lj6/b; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.j6.b$a.$allocate();
        ((api.j6.b$a) o0).$init(arg2, arg3, arg1);
        return o0;
    }

    /** b()Lr6/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.b) self).a;
        return o0;
    }

    /** c()Ljava/lang/Class; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.b) self).b;
        return o0;
    }
}
