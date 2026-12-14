package lowered.u3;

/** u3.g */
public final class g {
    /** Ljava/io/OutputStream; */
    public Object a;
    public long b;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "outputStream";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.u3.g) self).a = arg1;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.u3.g) self).b;
        return l0;
    }

    /** write([BI)V */
    public static void write(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L, lA1 = 0L;
        o0 = "data";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.u3.g) self).a;
        i1 = 0;
        o1 = null;
        ((api.java.io.OutputStream) o0).write(arg1, i1, arg2);
        l0 = ((api.u3.g) self).b;
        lA1 = (long) arg2;
        l0 = l0 + lA1;
        ((api.u3.g) self).b = l0;
        return;
    }
}
