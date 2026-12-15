package lowered.G0;

/** SlowDownNotificationManager.kt (G0.e) */
public final class SlowDownNotificationManager {
    /** LG0/e$c; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** La1/a; */
    public Object settingsManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ll1/a; */
    public Object vpnSettingsManager;
    /** LG0/c; */
    public Object notificationManager;
    /** LT0/g; */
    public Object protectionManager;
    /** Lh/g; */
    public Object logLevelManager;
    /** Ljava/lang/Object; */
    public Object sync;
    /** LS4/e; */
    public Object notificationId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G0.SlowDownNotificationManager$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G0.SlowDownNotificationManager$c) o0).$init(o1);
        api.G0.SlowDownNotificationManager.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.G0.SlowDownNotificationManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.G0.SlowDownNotificationManager.j = o0;
        return;
    }

    /** <init>(La1/a;Lcom/adguard/android/management/filtering/a;Ll1/a;LG0/c;LT0/g;Lh/g;Lm3/e;)V */
    public static void initialize(Object self, Object settingsManager, Object filteringManager, Object vpnSettingsManager, Object notificationManager, Object protectionManager, Object logLevelManager, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "vpnSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(vpnSettingsManager, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(notificationManager, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionManager, o0);
        o0 = "logLevelManager";
        api.kotlin.jvm.internal.Intrinsics.g(logLevelManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G0.SlowDownNotificationManager) self).settingsManager = settingsManager;
        ((api.G0.SlowDownNotificationManager) self).filteringManager = filteringManager;
        ((api.G0.SlowDownNotificationManager) self).vpnSettingsManager = vpnSettingsManager;
        ((api.G0.SlowDownNotificationManager) self).notificationManager = notificationManager;
        ((api.G0.SlowDownNotificationManager) self).protectionManager = protectionManager;
        ((api.G0.SlowDownNotificationManager) self).logLevelManager = logLevelManager;
        settingsManager = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) settingsManager).$init();
        ((api.G0.SlowDownNotificationManager) self).sync = settingsManager;
        o5 = api.G0.SlowDownNotificationManager$a.$allocate();
        ((api.G0.SlowDownNotificationManager$a) o5).$init(self);
        settingsManager = api.e4.StorageChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(settingsManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        logLevelManager = api.G0.SlowDownNotificationManager$b.$allocate();
        ((api.G0.SlowDownNotificationManager$b) logLevelManager).$init(self);
        settingsManager = api.T0.StateInfo.class;
        filteringManager = api.kotlin.jvm.internal.Reflection.b(settingsManager);
        iA3 = 0;
        vpnSettingsManager = null;
        iA4 = 0;
        notificationManager = null;
        iA5 = 1;
        settingsManager = bus;
        ((api.m3.Bus$e) settingsManager).b(filteringManager, iA3, iA4, iA5, logLevelManager);
        settingsManager = api.G0.SlowDownNotificationManager.j;
        filteringManager = "SlowDownNotificationManager has been initialized";
        ((api.C3.Logger) settingsManager).debug(filteringManager);
        return;
    }

    /** a(LG0/e;LT0/i;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.G0.SlowDownNotificationManager) arg1).e(arg2);
        return;
    }

    /** b(LG0/e;Le4/b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.G0.SlowDownNotificationManager) arg1).f(arg2);
        return;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G0.SlowDownNotificationManager$d.DebugLogLevel;
                    o1 = ((api.G0.SlowDownNotificationManager) self).settingsManager;
                    o1 = ((api.a1.SettingsManager) o1).getLogLevel();
                    o2 = api.com.adguard.android.storage.LogLevel.Debug;
                    i3 = 0;
                    o3 = null;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o3;
                case 3:
                    o1 = api.G0.SlowDownNotificationManager$d.PcapCapturing;
                    o2 = ((api.G0.SlowDownNotificationManager) self).vpnSettingsManager;
                    i2 = ((api.l1.VpnSettingsManager) o2).u2();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o3;
                case 6:
                    o2 = api.G0.SlowDownNotificationManager$d.HarCapturing;
                    o4 = ((api.G0.SlowDownNotificationManager) self).filteringManager;
                    i4 = ((api.com.adguard.android.management.filtering.FilteringManager) o4).getWriteHar();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = o2;
                case 8:
                    o0 = new api.G0.SlowDownNotificationManager$d[] {(api.G0.SlowDownNotificationManager$d) o0, (api.G0.SlowDownNotificationManager$d) o1, (api.G0.SlowDownNotificationManager$d) o3};
                    o0 = api.f7.q.r(o0);
                    return o0;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.G0.SlowDownNotificationManager) self).vpnSettingsManager;
        i1 = 0;
        o1 = null;
        ((api.l1.VpnSettingsManager) o0).z7(i1);
        o0 = ((api.G0.SlowDownNotificationManager) self).filteringManager;
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).setWriteHar(i1);
        o0 = ((api.G0.SlowDownNotificationManager) self).logLevelManager;
        o1 = api.com.adguard.android.storage.LogLevel.Default;
        ((api.h.LogLevelManager) o0).a(o1);
        return;
    }

    /** e(LT0/i;)V */
    public static void e(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    stateInfo = ((api.G0.SlowDownNotificationManager) self).sync;
                    bridge.Runtime.lock(stateInfo);
                case 1:
                    try {
                        o0 = ((api.G0.SlowDownNotificationManager) self).c();
                        o1 = ((api.G0.SlowDownNotificationManager) self).protectionManager;
                        i1 = ((api.T0.ProtectionManager) o1).y0();
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Collection) o0).isEmpty();
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.G0.SlowDownNotificationManager) self).g(o0);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.G0.SlowDownNotificationManager) self).protectionManager;
                        i0 = ((api.T0.ProtectionManager) o0).y0();
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.G0.SlowDownNotificationManager) self).notificationId;
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.G0.SlowDownNotificationManager) self).notificationManager;
                        ((api.S4.BaseNotificationManager) o1).k(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i0 = 0;
                        o0 = null;
                        ((api.G0.SlowDownNotificationManager) self).notificationId = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(stateInfo);
                    return;
                case 11:
                    bridge.Runtime.unlock(stateInfo);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Le4/b;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G0.SlowDownNotificationManager) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        event = ((api.e4.StorageChanged) event).a();
                        o1 = api.z1.StorageKey.LogLevel;
                        if (event == o1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = api.z1.StorageKey.WriteHAR;
                        if (event == o1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = api.z1.StorageKey.WritePcap;
                        if (event != o1) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        event = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        event = ((api.G0.SlowDownNotificationManager) self).c();
                        o1 = ((api.G0.SlowDownNotificationManager) self).protectionManager;
                        i1 = ((api.T0.ProtectionManager) o1).y0();
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.java.util.Collection) event).isEmpty();
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.G0.SlowDownNotificationManager) self).g(event);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        event = ((api.G0.SlowDownNotificationManager) self).notificationId;
                        if (event == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.G0.SlowDownNotificationManager) self).notificationManager;
                        ((api.S4.BaseNotificationManager) o1).k(event);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        iA1 = 0;
                        event = null;
                        ((api.G0.SlowDownNotificationManager) self).notificationId = event;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        event = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) event;
            }
        }
    }

    /** g(Ljava/util/List;)V */
    public static void g(Object self, Object reasons) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = api.G0.SlowDownNotificationManager$e.$allocate();
                    ((api.G0.SlowDownNotificationManager$e) o3).$init(reasons);
                    o2 = ((api.G0.SlowDownNotificationManager) self).notificationId;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G0.SlowDownNotificationManager) self).notificationManager;
                    o1 = api.G0.ChannelInfo.Protection;
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.S4.NotificationManager$a.c(o0, o1, o2, o3, o4, i5, o6);
                    block = 3; continue;
                case 2:
                    o0 = ((api.G0.SlowDownNotificationManager) self).notificationManager;
                    o1 = api.G0.ChannelInfo.Protection;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    iA1 = 0;
                    reasons = null;
                    o2 = o3;
                    o3 = reasons;
                    reasons = api.S4.NotificationManager$a.b(o0, o1, o2, o3, i4, o5);
                    ((api.G0.SlowDownNotificationManager) self).notificationId = reasons;
                case 3:
                    return;
            }
        }
    }
}
