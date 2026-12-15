package lowered.c6;

/** AesGcmSivKey.java (c6.t) */
public final class AesGcmSivKey {
    /** Lc6/v; */
    public Object a;
    /** Lr6/b; */
    public Object b;
    /** Lr6/a; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Lc6/v;Lr6/b;Lr6/a;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.c6.AeadKey) self).$init();
        ((api.c6.AesGcmSivKey) self).a = arg1;
        ((api.c6.AesGcmSivKey) self).b = arg2;
        ((api.c6.AesGcmSivKey) self).c = arg3;
        ((api.c6.AesGcmSivKey) self).d = arg4;
        return;
    }

    /** <init>(Lc6/v;Lr6/b;Lr6/a;Ljava/lang/Integer;Lc6/t$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.c6.AesGcmSivKey) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** a()Lc6/t$b; */
    public static Object a() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.c6.AesGcmSivKey$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.c6.AesGcmSivKey$b) o0).$init(o1);
        return o0;
    }
}
