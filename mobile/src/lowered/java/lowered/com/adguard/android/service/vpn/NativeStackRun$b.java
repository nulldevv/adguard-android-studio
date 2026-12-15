package lowered.com.adguard.android.service.vpn;

/** NativeStackRun.kt (com.adguard.android.service.vpn.a$b) */
public final class NativeStackRun$b {
    /** Lt7/a; */
    public Object e;
    /** Lcom/adguard/android/service/vpn/a; */
    public Object i;

    /** <init>(Lt7/a;Lcom/adguard/android/service/vpn/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.vpn.NativeStackRun$b) self).e = arg1;
        ((api.com.adguard.android.service.vpn.NativeStackRun$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.vpn.NativeStackRun$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.adguard.android.service.vpn.NativeStackRun$b) self).e;
                        ((api.t7.Functions$a) o0).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.com.adguard.android.service.vpn.NativeStackRun$b) self).i;
                    o0 = api.com.adguard.android.service.vpn.NativeStackRun.a(o0);
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.com.adguard.android.service.vpn.NativeStackRun$b) self).i;
                    o1 = api.com.adguard.android.service.vpn.NativeStackRun.a(o1);
                    ((api.java.util.concurrent.CountDownLatch) o1).countDown();
                    throw (Throwable) o0;
            }
        }
    }
}
