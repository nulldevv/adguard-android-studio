package lowered.com.adguard.android.service;

/** WatchdogService.kt (com.adguard.android.service.WatchdogService$a) */
public final class WatchdogService$a {
    /** Landroid/content/Context; */
    public Object context;
    /** LT0/g; */
    public Object protectionManager;
    /** La1/a; */
    public Object settingsManager;

    /** <init>(Landroid/content/Context;LT0/g;La1/a;Lm3/e;)V */
    public static void initialize(Object self, Object context, Object protectionManager, Object settingsManager, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        o0 = self;
        o1 = context;
        o2 = protectionManager;
        o3 = settingsManager;
        o4 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o4);
        o4 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionManager, o4);
        o4 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o4);
        o4 = "bus";
        o11 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(o11, o4);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.service.WatchdogService$a) o0).context = o1;
        ((api.com.adguard.android.service.WatchdogService$a) o0).protectionManager = o2;
        ((api.com.adguard.android.service.WatchdogService$a) o0).settingsManager = o3;
        o10 = api.com.adguard.android.service.WatchdogService$a$a.$allocate();
        ((api.com.adguard.android.service.WatchdogService$a$a) o10).$init(self);
        o1 = api.T0.StateInfo.class;
        o6 = api.kotlin.jvm.internal.Reflection.b(o1);
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 1;
        o5 = bus;
        ((api.m3.Bus$e) o5).b(o6, i7, i8, i9, o10);
        o10 = api.com.adguard.android.service.WatchdogService$a$b.$allocate();
        ((api.com.adguard.android.service.WatchdogService$a$b) o10).$init(self);
        o1 = api.e4.StorageChanged.class;
        o6 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.m3.Bus$e) o5).b(o6, i7, i8, i9, o10);
        o1 = api.com.adguard.android.service.WatchdogService.o;
        o1 = api.com.adguard.android.service.WatchdogService$b.n(o1);
        o2 = "WatchdogService.BusListener has been initialized";
        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
        return;
    }

    /** a(Lcom/adguard/android/service/WatchdogService$a;LT0/i;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService$a) arg1).c(arg2);
        return;
    }

    /** b(Lcom/adguard/android/service/WatchdogService$a;Le4/b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService$a) arg1).d(arg2);
        return;
    }

    /** c(LT0/i;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.service.WatchdogService$a) self).settingsManager;
                        i0 = ((api.a1.SettingsManager) o0).getWatchdogEnabled();
                        if (i0 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = api.com.adguard.android.service.WatchdogService$a$c$a.$allocate();
                        o0 = "Watchdog state is disabled";
                        ((api.com.adguard.android.service.WatchdogService$a$c$a) arg1).$init(o0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.T0.StateInfo) arg1).f();
                        o1 = api.T0.StateInfo$d.Paused;
                        if (o0 != o1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = api.com.adguard.android.service.WatchdogService$a$c$c.$allocate();
                        o0 = "Watchdog has been disabled because Protection paused";
                        ((api.com.adguard.android.service.WatchdogService$a$c$c) arg1).$init(o0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.T0.StateInfo) arg1).f();
                        o1 = api.T0.StateInfo$d.Stopped;
                        if (o0 != o1) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.adguard.android.service.WatchdogService$a$c$c.$allocate();
                        o0 = "Watchdog has been disabled because Protection stopped";
                        ((api.com.adguard.android.service.WatchdogService$a$c$c) arg1).$init(o0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.T0.StateInfo) arg1).f();
                        o1 = api.T0.StateInfo$d.Started;
                        if (o0 != o1) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        arg1 = api.com.adguard.android.service.WatchdogService$a$c$b.$allocate();
                        o0 = "Watchdog has been started and Protection is running";
                        ((api.com.adguard.android.service.WatchdogService$a$c$b) arg1).$init(o0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o0 = api.com.adguard.android.service.WatchdogService$a$c$a.$allocate();
                        arg1 = ((api.T0.StateInfo) arg1).f();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Protection\'s state ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append$2(arg1);
                        arg1 = " doesn\'t influence Watchdog";
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.com.adguard.android.service.WatchdogService$a$c$a) o0).$init(arg1);
                        arg1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        ((api.com.adguard.android.service.WatchdogService$a) self).e(arg1);
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    return;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Le4/b;)V */
    public static void d(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.e4.StorageChanged) event).a();
                        i1 = (o0 instanceof api.z1.StorageKey ? 1 : 0);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.z1.StorageKey.class);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        event = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (o0 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = api.com.adguard.android.service.WatchdogService.o;
                        o0 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                        event = ((api.e4.StorageChanged) event).a();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Unknown storage key: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append$2(event);
                        event = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.AsyncLoggerDecorator) o0).debug(event);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return;
                case 8:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$d.a;
                        i1 = ((api.java.lang.Enum) o0).ordinal();
                        iA1 = ((int[]) event)[i1];
                        i1 = 1;
                        if (iA1 == i1) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        i1 = 2;
                        if (iA1 == i1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$c$a.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Setting ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append$2(o0);
                        o0 = " doesn\'t influence Watchdog";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.com.adguard.android.service.WatchdogService$a$c$a) event).$init(o0);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        event = ((api.com.adguard.android.service.WatchdogService$a) self).settingsManager;
                        iA1 = ((api.a1.SettingsManager) event).getWatchdogEnabled();
                        if (iA1 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$c$a.$allocate();
                        o0 = "Watchdog is disabled";
                        ((api.com.adguard.android.service.WatchdogService$a$c$a) event).$init(o0);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        event = ((api.com.adguard.android.service.WatchdogService$a) self).protectionManager;
                        iA1 = ((api.T0.ProtectionManager) event).z0();
                        if (iA1 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$c$b.$allocate();
                        o0 = "Watchdog has been started and Protection is running";
                        ((api.com.adguard.android.service.WatchdogService$a$c$b) event).$init(o0);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$c$a.$allocate();
                        o0 = "";
                        ((api.com.adguard.android.service.WatchdogService$a$c$a) event).$init(o0);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        event = ((api.com.adguard.android.service.WatchdogService$a) self).settingsManager;
                        iA1 = ((api.a1.SettingsManager) event).getWatchdogEnabled();
                        if (iA1 != 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$c$c.$allocate();
                        o0 = "Watchdog has been disabled";
                        ((api.com.adguard.android.service.WatchdogService$a$c$c) event).$init(o0);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        event = ((api.com.adguard.android.service.WatchdogService$a) self).protectionManager;
                        iA1 = ((api.T0.ProtectionManager) event).z0();
                        if (iA1 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$c$b.$allocate();
                        o0 = "Watchdog has been enabled and Protection is running";
                        ((api.com.adguard.android.service.WatchdogService$a$c$b) event).$init(o0);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        event = api.com.adguard.android.service.WatchdogService$a$c$a.$allocate();
                        o0 = "";
                        ((api.com.adguard.android.service.WatchdogService$a$c$a) event).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        ((api.com.adguard.android.service.WatchdogService$a) self).e(event);
                        event = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    bridge.Runtime.unlock(self);
                    return;
                case 23:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) event;
            }
        }
    }

    /** e(Lcom/adguard/android/service/WatchdogService$a$c;)V */
    public static void e(Object self, Object action) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.WatchdogService.o;
                    o1 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    o2 = ((api.com.adguard.android.service.WatchdogService$a$c) action).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Action on Bus event is \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).debug(o2);
                    i1 = (action instanceof api.com.adguard.android.service.WatchdogService$a$c$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    action = ((api.com.adguard.android.service.WatchdogService$a) self).context;
                    ((api.d4.AbstractServiceCompanion) o0).e(action);
                    block = 5; continue;
                case 2:
                    i1 = (action instanceof api.com.adguard.android.service.WatchdogService$a$c$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    action = ((api.com.adguard.android.service.WatchdogService$a) self).context;
                    ((api.com.adguard.android.service.WatchdogService$b) o0).k(action);
                    block = 5; continue;
                case 4:
                    iA1 = (action instanceof api.com.adguard.android.service.WatchdogService$a$c$a ? 1 : 0);
                case 5:
                    return;
            }
        }
    }
}
