package lowered.x8;

/** x8.f1 */
public final class f1 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.io.IOException) self).$init();
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.io.IOException) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.io.IOException) self).$init(arg1);
        ((api.java.lang.Throwable) self).initCause(arg2);
        return;
    }
}
