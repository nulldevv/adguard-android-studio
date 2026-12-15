package lowered.com.adguard.android.service;

/** WatchdogService.kt (com.adguard.android.service.WatchdogService$a$c$b) */
public final class WatchdogService$a$c$b {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object message) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Start watchdog: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(message);
        message = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.service.WatchdogService$a$c) self).$init(message, o0);
        return;
    }
}
