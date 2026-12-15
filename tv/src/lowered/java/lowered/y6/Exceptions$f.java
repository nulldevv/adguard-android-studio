package lowered.y6;

/** Exceptions.kt (y6.f) */
public final class Exceptions$f {
    /** Ljava/io/File; */
    public Object file;
    /** Ljava/io/File; */
    public Object other;
    public String reason;

    /** <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V */
    public static void initialize(Object self, Object file, Object other, Object reason) throws Throwable {
        Object o0 = null;
        o0 = "file";
        api.kotlin.jvm.internal.Intrinsics.f(file, o0);
        o0 = api.y6.Exceptions$d.a(file, other, reason);
        ((api.java.io.IOException) self).$init(o0);
        ((api.y6.Exceptions$f) self).file = file;
        ((api.y6.Exceptions$f) self).other = other;
        ((api.y6.Exceptions$f) self).reason = reason;
        return;
    }
}
