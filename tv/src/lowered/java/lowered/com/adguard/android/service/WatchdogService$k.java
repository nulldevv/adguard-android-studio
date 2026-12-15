package lowered.com.adguard.android.service;

/** WatchdogService.kt (com.adguard.android.service.WatchdogService$k) */
public final class WatchdogService$k {
    /** Lcom/adguard/android/service/WatchdogService; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;

    /** <init>(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.WatchdogService$k) self).e = arg1;
        ((api.com.adguard.android.service.WatchdogService$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.WatchdogService$k) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.WatchdogService$k) self).e;
                    o0 = api.com.adguard.android.service.WatchdogService.g(o0);
                    o1 = ((api.com.adguard.android.service.WatchdogService$k) self).e;
                    o2 = ((api.com.adguard.android.service.WatchdogService$k) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o3 = api.com.adguard.android.service.WatchdogService.o;
                        o3 = api.com.adguard.android.service.WatchdogService$b.n(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        api.com.adguard.android.service.WatchdogService.a(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = caughtError;
                case 5:
                    try {
                        o2 = "Error occurred while method running safe with sync";
                        ((api.F2.Logger) o3).error(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
