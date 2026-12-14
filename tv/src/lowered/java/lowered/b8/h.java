package lowered.b8;

/** b8.h */
public final class h {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Child of the scoped flow was cancelled";
        ((api.java.util.concurrent.CancellationException) self).$init(o0);
        return;
    }

    /** fillInStackTrace()Ljava/lang/Throwable; */
    public static Object fillInStackTrace(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.StackTraceElement[i0];
        ((api.java.lang.Throwable) self).setStackTrace(o0);
        return self;
    }
}
