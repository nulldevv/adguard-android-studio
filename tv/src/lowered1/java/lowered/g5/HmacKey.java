package lowered.g5;

/** HmacKey.java (g5.i) */
public final class HmacKey {
    /** Lg5/l; */
    public Object a;
    /** Ln5/b; */
    public Object b;
    /** Ln5/a; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Lg5/l;Ln5/b;Ln5/a;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.g5.MacKey) self).$init();
        ((api.g5.HmacKey) self).a = arg1;
        ((api.g5.HmacKey) self).b = arg2;
        ((api.g5.HmacKey) self).c = arg3;
        ((api.g5.HmacKey) self).d = arg4;
        return;
    }

    /** <init>(Lg5/l;Ln5/b;Ln5/a;Ljava/lang/Integer;Lg5/i$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.g5.HmacKey) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** c()Lg5/i$b; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g5.HmacKey$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g5.HmacKey$b) o0).$init(o1);
        return o0;
    }

    /** a()Ln5/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g5.HmacKey) self).c;
        return o0;
    }

    /** b()Lg5/q; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g5.HmacKey) self).d();
        return o0;
    }

    /** d()Lg5/l; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g5.HmacKey) self).a;
        return o0;
    }
}
