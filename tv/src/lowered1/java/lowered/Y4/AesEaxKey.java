package lowered.Y4;

/** AesEaxKey.java (Y4.g) */
public final class AesEaxKey {
    /** LY4/i; */
    public Object a;
    /** Ln5/b; */
    public Object b;
    /** Ln5/a; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(LY4/i;Ln5/b;Ln5/a;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.Y4.AeadKey) self).$init();
        ((api.Y4.AesEaxKey) self).a = arg1;
        ((api.Y4.AesEaxKey) self).b = arg2;
        ((api.Y4.AesEaxKey) self).c = arg3;
        ((api.Y4.AesEaxKey) self).d = arg4;
        return;
    }

    /** <init>(LY4/i;Ln5/b;Ln5/a;Ljava/lang/Integer;LY4/g$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.Y4.AesEaxKey) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** a()LY4/g$b; */
    public static Object a() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Y4.AesEaxKey$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Y4.AesEaxKey$b) o0).$init(o1);
        return o0;
    }
}
