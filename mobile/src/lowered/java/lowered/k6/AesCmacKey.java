package lowered.k6;

/** AesCmacKey.java (k6.a) */
public final class AesCmacKey {
    /** Lk6/d; */
    public Object a;
    /** Lr6/b; */
    public Object b;
    /** Lr6/a; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Lk6/d;Lr6/b;Lr6/a;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.k6.MacKey) self).$init();
        ((api.k6.AesCmacKey) self).a = arg1;
        ((api.k6.AesCmacKey) self).b = arg2;
        ((api.k6.AesCmacKey) self).c = arg3;
        ((api.k6.AesCmacKey) self).d = arg4;
        return;
    }

    /** <init>(Lk6/d;Lr6/b;Lr6/a;Ljava/lang/Integer;Lk6/a$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.k6.AesCmacKey) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** c()Lk6/a$b; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k6.AesCmacKey$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k6.AesCmacKey$b) o0).$init(o1);
        return o0;
    }

    /** a()Lr6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.AesCmacKey) self).c;
        return o0;
    }

    /** b()Lk6/q; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.AesCmacKey) self).d();
        return o0;
    }

    /** d()Lk6/d; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k6.AesCmacKey) self).a;
        return o0;
    }
}
