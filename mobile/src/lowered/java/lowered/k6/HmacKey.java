package lowered.k6;

/** HmacKey.java (k6.i) */
public final class HmacKey {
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
        ((api.k6.MacKey) self).$init();
        ((api.k6.HmacKey) self).a = arg1;
        ((api.k6.HmacKey) self).b = arg2;
        ((api.k6.HmacKey) self).c = arg3;
        ((api.k6.HmacKey) self).d = arg4;
        return;
    }

    /** <init>(Lk6/l;Lr6/b;Lr6/a;Ljava/lang/Integer;Lk6/i$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.k6.HmacKey) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** c()Lk6/i$b; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k6.HmacKey$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k6.HmacKey$b) o0).$init(o1);
        return o0;
    }

    /** a()Lr6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.HmacKey) self).c;
        return o0;
    }

    /** b()Lk6/q; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.HmacKey) self).d();
        return o0;
    }

    /** d()Lk6/l; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.HmacKey) self).a;
        return o0;
    }
}
