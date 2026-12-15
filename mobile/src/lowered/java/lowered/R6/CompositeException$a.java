package lowered.R6;

/** CompositeException.java (R6.a$a) */
public final class CompositeException$a {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.RuntimeException) self).$init(arg1);
        return;
    }

    /** fillInStackTrace()Ljava/lang/Throwable; */
    public static Object fillInStackTrace(Object self) throws Throwable {
        bridge.Runtime.lock(self);
        bridge.Runtime.unlock(self);
        return self;
    }
}
