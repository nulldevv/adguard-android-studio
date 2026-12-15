package lowered.com.adguard.android.service;

/** WatchdogService.kt (com.adguard.android.service.WatchdogService$d) */
public final class WatchdogService$d {
    /** Lcom/adguard/android/service/WatchdogService; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;

    /** <init>(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.WatchdogService$d) self).e = arg1;
        ((api.com.adguard.android.service.WatchdogService$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.WatchdogService$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.WatchdogService$d) self).e;
                    o0 = api.com.adguard.android.service.WatchdogService.g(o0);
                    o1 = ((api.com.adguard.android.service.WatchdogService$d) self).e;
                    o2 = ((api.com.adguard.android.service.WatchdogService$d) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o3 = api.com.adguard.android.service.WatchdogService.o;
                        o4 = api.com.adguard.android.service.WatchdogService$b.n(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 2:
                    try {
                        o5 = api.com.adguard.android.service.WatchdogService$b.n(o3);
                        o6 = "Checking if application is alive and working";
                        ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                        o5 = api.W3.Respawner.a;
                        o6 = api.G2.ContextExtensions.a(o1);
                        o5 = ((api.W3.Respawner) o5).g(o6);
                        i6 = 1;
                        if (o5 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i7 = i6;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i7 = 0;
                        o7 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        if (o5 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.m3.Future) o5).c();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o5 = api.com.adguard.android.service.WatchdogService.e(o1);
                        i5 = ((api.a1.SettingsManager) o5).getWatchdogEnabled();
                        o8 = api.com.adguard.android.service.WatchdogService.c(o1);
                        i8 = ((api.T0.ProtectionManager) o8).z0();
                        o9 = api.com.adguard.android.service.WatchdogService.d(o1);
                        i9 = ((api.Y0.ProtectionSettingsManager) o9).d0();
                        o10 = api.com.adguard.android.service.WatchdogService$b.n(o3);
                        o11 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o11).$init();
                        o12 = "Process restarted: ";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append$2(i7);
                        o12 = ", watchdog enabled: ";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append$2(i5);
                        o12 = ", protection stopped or paused: ";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append$2(i8);
                        o12 = ", last time protection enabled: ";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append$2(i9);
                        o11 = ((api.java.lang.StringBuilder) o11).$toString();
                        ((api.C3.AsyncLoggerDecorator) o10).debug(o11);
                        o5 = ((api.com.adguard.android.service.WatchdogService$b) o3).o(i7, i5, i8, i9);
                        o3 = api.com.adguard.android.service.WatchdogService$b.n(o3);
                        o7 = ((api.com.adguard.android.service.WatchdogService$c) o5).getLoggerAction();
                        ((api.kotlin.jvm.functions.Function1) o7).invoke(o3);
                        o3 = api.com.adguard.android.service.WatchdogService$d$a.a;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        i3 = ((int[]) o3)[i5];
                        if (i3 == i6) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        i5 = 2;
                        if (i3 == i5) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i2 = 3;
                        if (i3 == i2) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        i2 = 4;
                        if (i3 == i2) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        ((api.android.app.Service) o1).stopSelf();
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        api.com.adguard.android.service.WatchdogService.h(o1);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        api.com.adguard.android.service.WatchdogService.a(o1, o2);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        l5 = api.com.adguard.android.service.WatchdogService.b(o1);
                        i3 = api.com.adguard.android.service.WatchdogService.i(o1, o2, l5);
                        if (i3 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        api.com.adguard.android.service.WatchdogService.a(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    block = 20; continue;
                case 19:
                    try {
                        o2 = "Error occurred while method running safe with sync";
                        ((api.C3.Logger) o4).error(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 20:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    bridge.Runtime.unlock(o0);
                    return;
                case 22:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
