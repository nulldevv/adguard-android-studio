package lowered.k6;

/** k6.i */
public final class i {
    /** Lk6/l; */
    public Object a;
    /** Lr6/b; */
    public Object b;
    /** Lr6/a; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Lk6/l;Lr6/b;Lr6/a;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.k6.p) self).$init();
        ((api.k6.i) self).a = arg1;
        ((api.k6.i) self).b = arg2;
        ((api.k6.i) self).c = arg3;
        ((api.k6.i) self).d = arg4;
        return;
    }

    /** <init>(Lk6/l;Lr6/b;Lr6/a;Ljava/lang/Integer;Lk6/i$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.k6.i) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** c()Lk6/i$b; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k6.i$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k6.i$b) o0).$init(o1);
        return o0;
    }

    /** a()Lr6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.i) self).c;
        return o0;
    }

    /** b()Lk6/q; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.i) self).d();
        return o0;
    }

    /** d()Lk6/l; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.i) self).a;
        return o0;
    }
}
