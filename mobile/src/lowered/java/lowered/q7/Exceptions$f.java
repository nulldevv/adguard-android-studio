package lowered.q7;

/** Exceptions.kt (q7.f) */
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
        api.kotlin.jvm.internal.Intrinsics.g(file, o0);
        o0 = api.q7.Exceptions$d.a(file, other, reason);
        ((api.java.io.IOException) self).$init(o0);
        ((api.q7.Exceptions$f) self).file = file;
        ((api.q7.Exceptions$f) self).other = other;
        ((api.q7.Exceptions$f) self).reason = reason;
        return;
    }
}
