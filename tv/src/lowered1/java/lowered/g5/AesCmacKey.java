package lowered.g5;

/** AesCmacKey.java (g5.a) */
public final class AesCmacKey {
    /** Lg5/d; */
    public Object a;
    /** Ln5/b; */
    public Object b;
    /** Ln5/a; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Lg5/d;Ln5/b;Ln5/a;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.g5.MacKey) self).$init();
        ((api.g5.AesCmacKey) self).a = arg1;
        ((api.g5.AesCmacKey) self).b = arg2;
        ((api.g5.AesCmacKey) self).c = arg3;
        ((api.g5.AesCmacKey) self).d = arg4;
        return;
    }

    /** <init>(Lg5/d;Ln5/b;Ln5/a;Ljava/lang/Integer;Lg5/a$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.g5.AesCmacKey) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** c()Lg5/a$b; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g5.AesCmacKey$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g5.AesCmacKey$b) o0).$init(o1);
        return o0;
    }

    /** a()Ln5/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g5.AesCmacKey) self).c;
        return o0;
    }

    /** b()Lg5/q; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g5.AesCmacKey) self).d();
        return o0;
    }

    /** d()Lg5/d; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g5.AesCmacKey) self).a;
        return o0;
    }
}
