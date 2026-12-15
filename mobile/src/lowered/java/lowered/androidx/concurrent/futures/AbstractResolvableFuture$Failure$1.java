package lowered.androidx.concurrent.futures;

/** AbstractResolvableFuture.java (androidx.concurrent.futures.AbstractResolvableFuture$Failure$1) */
public final class AbstractResolvableFuture$Failure$1 {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Throwable) self).$init(arg1);
        return;
    }

    /** fillInStackTrace()Ljava/lang/Throwable; */
    public static Object fillInStackTrace(Object self) throws Throwable {
        bridge.Runtime.lock(self);
        bridge.Runtime.unlock(self);
        return self;
    }
}
