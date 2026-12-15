package lowered.com.adguard.android.service;

/** SamsungPayService.kt (com.adguard.android.service.SamsungPayService$c) */
public final class SamsungPayService$c {
    /** Lcom/adguard/android/service/SamsungPayService; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;

    /** <init>(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.SamsungPayService$c) self).e = arg1;
        ((api.com.adguard.android.service.SamsungPayService$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.SamsungPayService$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0, i6 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.SamsungPayService$c) self).e;
                    o0 = api.com.adguard.android.service.SamsungPayService.c(o0);
                    o1 = ((api.com.adguard.android.service.SamsungPayService$c) self).e;
                    o2 = ((api.com.adguard.android.service.SamsungPayService$c) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o3 = api.com.adguard.android.service.SamsungPayService.m;
                        o4 = api.com.adguard.android.service.SamsungPayService$b.n(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        i5 = api.com.adguard.android.service.SamsungPayService.b(o1);
                        if (i5 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = api.com.adguard.android.service.SamsungPayService$b.n(o3);
                        o3 = "SamsungPayService is not started, do nothing";
                        ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                        ((api.android.app.Service) o1).stopSelf();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i5 = api.com.adguard.android.service.SamsungPayService.d(o1);
                        if (i5 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = "Check Samsung Pay foreground state";
                        l5 = 10000L;
                        api.com.adguard.android.service.SamsungPayService$b.o(o3, o2, o1, l5);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o3 = api.com.adguard.android.service.SamsungPayService.a(o1);
                        i5 = 1;
                        i6 = 0;
                        o6 = null;
                        api.T0.ProtectionStarter$a.a(o3, o6, i5, o6);
                        api.com.adguard.android.service.SamsungPayService.e(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    try {
                        o2 = "Error occurred while method running safe with sync";
                        ((api.C3.Logger) o4).error(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return;
                case 12:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
