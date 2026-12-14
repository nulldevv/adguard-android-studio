package lowered.y6;

/** y6.f */
public final class f {
    /** Ljava/io/File; */
    public Object e;
    /** Ljava/io/File; */
    public Object i;
    public String j;

    /** <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "file";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.y6.d.a(arg1, arg2, arg3);
        ((api.java.io.IOException) self).$init(o0);
        ((api.y6.f) self).e = arg1;
        ((api.y6.f) self).i = arg2;
        ((api.y6.f) self).j = arg3;
        return;
    }
}
