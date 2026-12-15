package lowered.com.adguard.android.service;

/** SamsungPayService.kt (com.adguard.android.service.SamsungPayService$d) */
public final class SamsungPayService$d {
    /** Lcom/adguard/android/service/SamsungPayService; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;

    /** <init>(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.SamsungPayService$d) self).e = arg1;
        ((api.com.adguard.android.service.SamsungPayService$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.SamsungPayService$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.SamsungPayService$d) self).e;
                    o0 = api.com.adguard.android.service.SamsungPayService.c(o0);
                    o1 = ((api.com.adguard.android.service.SamsungPayService$d) self).e;
                    o2 = ((api.com.adguard.android.service.SamsungPayService$d) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o3 = api.com.adguard.android.service.SamsungPayService.m;
                        o4 = api.com.adguard.android.service.SamsungPayService$b.n(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 2:
                    try {
                        i5 = api.com.adguard.android.service.SamsungPayService.b(o1);
                        if (i5 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.com.adguard.android.service.SamsungPayService$b.n(o3);
                        o2 = "SamsungPayService is already started, do nothing";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i5 = api.com.adguard.android.service.SamsungPayService.d(o1);
                        if (i5 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = api.com.adguard.android.service.SamsungPayService$b.n(o3);
                        o3 = "Samsung Pay is not foreground, do nothing";
                        ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                        ((api.android.app.Service) o1).stopSelf();
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o5 = api.com.adguard.android.service.SamsungPayService.a(o1);
                        o6 = api.T0.StateInfo$c$d.a;
                        ((api.T0.ProtectionManager) o5).I0(o6);
                        o5 = api.com.adguard.android.service.SamsungPayService$b.n(o3);
                        o6 = "Starting SamsungPayService";
                        ((api.C3.AsyncLoggerDecorator) o5).info(o6);
                        o5 = "Check Samsung Pay foreground state";
                        l6 = 10000L;
                        i2 = api.com.adguard.android.service.SamsungPayService$b.o(o3, o2, o5, l6);
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i2 = 1;
                        api.com.adguard.android.service.SamsungPayService.f(o1, i2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.android.app.Service) o1).stopSelf();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    try {
                        o2 = "Error occurred while method running safe with sync";
                        ((api.C3.Logger) o4).error(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
