package lowered.Q3;

/** Q3.s */
public final class s {
    /** Ljava/io/OutputStream; */
    public Object a;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "out";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Q3.s) self).a = arg1;
        return;
    }

    /** a([BII)V */
    public static void a(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "buffer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.Q3.s) self).a;
        ((api.java.io.OutputStream) o0).write(arg1, arg2, arg3);
        return;
    }
}
