package lowered.n;

/** BatteryManager.kt (n.a) */
public final class BatteryManager {
    /** Ln/a$c; */
    public static Object p;
    /** LF2/n; */
    public static Object q;
    /** Lp1/a; */
    public Object storage;
    /** Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public Object applicationLifecycleManager;
    /** LI2/e; */
    public Object connectivityManager;
    /** Lp2/e; */
    public Object bus;
    /** LT2/d; */
    public Object httpDataUsageMonitor;
    /** Lp2/M; */
    public Object threading;
    /** Lo/a; */
    public Object powerProfilePropertiesCollector;
    public long userHz;
    /** Landroid/os/health/SystemHealthManager; */
    public Object systemHealthManager;
    public long lastCpuTime;
    public long lastChildCpuTime;
    public int mobileBytesTransmitted;
    public int wifiBytesTransmitted;
    public double jiffyMillis;
    /** Lp2/K; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n.BatteryManager$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n.BatteryManager$c) o0).$init(o1);
        api.n.BatteryManager.p = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.n.BatteryManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.n.BatteryManager.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LI2/e;Lp2/e;LT2/d;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object storage, Object applicationLifecycleManager, Object connectivityManager, Object bus, Object httpDataUsageMonitor, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA4 = 0, iA6 = 0;
        long l0 = 0L, lA2 = 0L, lA3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = "storage";
                    api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
                    o0 = "applicationLifecycleManager";
                    api.kotlin.jvm.internal.Intrinsics.f(applicationLifecycleManager, o0);
                    o0 = "connectivityManager";
                    api.kotlin.jvm.internal.Intrinsics.f(connectivityManager, o0);
                    o0 = "bus";
                    api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
                    o0 = "httpDataUsageMonitor";
                    api.kotlin.jvm.internal.Intrinsics.f(httpDataUsageMonitor, o0);
                    o0 = "threading";
                    api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.n.BatteryManager) self).storage = storage;
                    ((api.n.BatteryManager) self).applicationLifecycleManager = applicationLifecycleManager;
                    ((api.n.BatteryManager) self).connectivityManager = connectivityManager;
                    ((api.n.BatteryManager) self).bus = bus;
                    ((api.n.BatteryManager) self).httpDataUsageMonitor = httpDataUsageMonitor;
                    ((api.n.BatteryManager) self).threading = threading;
                    iA2 = api.android.system.OsConstants._SC_CLK_TCK;
                    lA2 = api.android.system.Os.sysconf(iA2);
                    ((api.n.BatteryManager) self).userHz = lA2;
                    connectivityManager = "systemhealth";
                    connectivityManager = ((api.android.content.Context) context).getSystemService(connectivityManager);
                    iA6 = (connectivityManager instanceof api.android.os.health.SystemHealthManager ? 1 : 0);
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    connectivityManager = bridge.Runtime.cast(connectivityManager, api.android.os.health.SystemHealthManager.class);
                    block = 3; continue;
                case 2:
                    iA4 = 0;
                    connectivityManager = null;
                case 3:
                    ((api.n.BatteryManager) self).systemHealthManager = connectivityManager;
                    lA2 = Double.doubleToRawLongBits((double) lA2);
                    l0 = 4652007308841189376L;
                    lA2 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA2) / Double.longBitsToDouble(l0));
                    ((api.n.BatteryManager) self).jiffyMillis = Double.longBitsToDouble(lA2);
                    storage = "battery-manager";
                    storage = ((api.p2.Threading) threading).b(storage);
                    ((api.n.BatteryManager) self).singleThread = storage;
                    o5 = api.n.BatteryManager$a.$allocate();
                    ((api.n.BatteryManager$a) o5).$init(self);
                    storage = api.com.adguard.android.management.ApplicationLifecycleManager$b.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(storage);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 1;
                    o0 = bus;
                    ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
                case 4:
                    try {
                        storage = api.android.content.res.Resources.getSystem();
                        applicationLifecycleManager = "power_profile";
                        connectivityManager = "xml";
                        bus = "android";
                        iA2 = ((api.android.content.res.Resources) storage).getIdentifier(applicationLifecycleManager, connectivityManager, bus);
                        applicationLifecycleManager = api.o.PowerProfileXmlPropertiesCollector.$allocate();
                        ((api.o.PowerProfileXmlPropertiesCollector) applicationLifecycleManager).$init(context, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    context = api.n.BatteryManager.q;
                    storage = "Failed to create PowerProfileProxy, using fallback instead";
                    ((api.F2.Logger) context).warn(storage);
                    applicationLifecycleManager = api.o.PowerProfilePropertiesFallbackCollector.$allocate();
                    ((api.o.PowerProfilePropertiesFallbackCollector) applicationLifecycleManager).$init();
                case 7:
                    ((api.n.BatteryManager) self).powerProfilePropertiesCollector = applicationLifecycleManager;
                    ((api.n.BatteryManager) self).i();
                    context = ((api.n.BatteryManager) self).threading;
                    context = ((api.p2.Threading) context).getBackground();
                    storage = api.n.BatteryManager$b.$allocate();
                    ((api.n.BatteryManager$b) storage).$init(self);
                    lA3 = 600000L;
                    ((api.p2.WorkExecutor$O) context).d(lA3, storage);
                    return;
            }
        }
    }

    /** a(Ln/a;)Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.n.BatteryManager) arg1).applicationLifecycleManager;
        return arg1;
    }

    /** b(Ln/a;Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.n.BatteryManager) arg1).j(arg2);
        return;
    }

    /** c(Ln/a;J)V */
    public static void c(Object arg1, long arg2) throws Throwable {
        ((api.n.BatteryManager) arg1).l(arg2);
        return;
    }

    /** d(Ln/a;Z)V */
    public static void d(Object arg1, int arg2) throws Throwable {
        ((api.n.BatteryManager) arg1).o(arg2);
        return;
    }

    /** e(Ln/a;J)V */
    public static void e(Object arg1, long arg2) throws Throwable {
        ((api.n.BatteryManager) arg1).p(arg2);
        return;
    }

    /** f(Ln/b;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n.BatteryManager.q;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.n.BatteryManager) self).systemHealthManager;
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.android.os.health.SystemHealthManager) o2).takeMyUidSnapshot();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = caughtError;
                    o3 = "Failed to get health stats for current snapshot";
                    ((api.F2.Logger) o0).error(o3, o2);
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 7:
                    i0 = 10063;
                    i2 = ((api.android.os.health.HealthStats) o1).hasMeasurement(i0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    l2 = ((api.android.os.health.HealthStats) o1).getMeasurement(i0);
                    block = 10; continue;
                case 9:
                    l2 = 0L;
                case 10:
                    i0 = 10062;
                    i4 = ((api.android.os.health.HealthStats) o1).hasMeasurement(i0);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    l0 = ((api.android.os.health.HealthStats) o1).getMeasurement(i0);
                    l2 = l2 + l0;
                case 12:
                    l0 = Double.doubleToRawLongBits((double) l2);
                    l2 = Double.doubleToRawLongBits(((api.n.BatteryManager) self).jiffyMillis);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    ((api.n.BatteryUsageStatHistoryItem) arg1).setCpuTime(l0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** g(Z)Ln/b; */
    public static Object g(Object self, int foreground) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i14 = 0, i16 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o15 = api.n.BatteryUsageStatHistoryItem.$allocate();
                    i14 = 127;
                    i16 = 0;
                    o16 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    l6 = 0L;
                    l8 = 0L;
                    l10 = 0L;
                    l12 = 0L;
                    o1 = o15;
                    o0 = o15;
                    o15 = o16;
                    ((api.n.BatteryUsageStatHistoryItem) o1).$init(i2, i3, l4, l6, l8, l10, l12, i14, o15);
                    i1 = foreground;
                    ((api.n.BatteryUsageStatHistoryItem) o0).setForeground(i1);
                    i1 = api.android.os.Process.myPid();
                    ((api.n.BatteryUsageStatHistoryItem) o0).setPid(i1);
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.n.BatteryUsageStatHistoryItem) o0).setTimestamp(l1);
                    o1 = o0;
                    o0 = self;
                    i2 = ((api.n.BatteryManager) o0).f(o1);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    return o1;
                case 2:
                    l2 = ((api.n.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    l4 = ((api.n.BatteryManager) o0).lastCpuTime;
                    i2 = Long.compare(l2, l4);
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    l2 = ((api.n.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    ((api.n.BatteryManager) o0).lastCpuTime = l2;
                    l2 = ((api.n.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    ((api.n.BatteryManager) o0).lastChildCpuTime = l2;
                case 4:
                    l2 = ((api.n.BatteryManager) o0).lastCpuTime;
                    l4 = 0L;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    l2 = ((api.n.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    ((api.n.BatteryManager) o0).lastCpuTime = l2;
                case 6:
                    l2 = ((api.n.BatteryManager) o0).lastChildCpuTime;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    l2 = ((api.n.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    ((api.n.BatteryManager) o0).lastChildCpuTime = l2;
                case 8:
                    l2 = ((api.n.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    l4 = ((api.n.BatteryManager) o0).lastCpuTime;
                    l2 = l2 - l4;
                    ((api.n.BatteryUsageStatHistoryItem) o1).setCpuTime(l2);
                    l2 = ((api.n.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    l4 = ((api.n.BatteryManager) o0).lastChildCpuTime;
                    l2 = l2 - l4;
                    ((api.n.BatteryUsageStatHistoryItem) o1).setChildCpuTime(l2);
                    i2 = ((api.n.BatteryManager) o0).wifiBytesTransmitted;
                    l2 = (long) i2;
                    ((api.n.BatteryUsageStatHistoryItem) o1).setWifiBytesTransmitted(l2);
                    i2 = ((api.n.BatteryManager) o0).mobileBytesTransmitted;
                    l2 = (long) i2;
                    ((api.n.BatteryUsageStatHistoryItem) o1).setMobileBytesTransmitted(l2);
                    i2 = 0;
                    o2 = null;
                    ((api.n.BatteryManager) o0).wifiBytesTransmitted = i2;
                    ((api.n.BatteryManager) o0).mobileBytesTransmitted = i2;
                    l2 = ((api.n.BatteryManager) o0).lastCpuTime;
                    l4 = ((api.n.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    l2 = l2 + l4;
                    ((api.n.BatteryManager) o0).lastCpuTime = l2;
                    l2 = ((api.n.BatteryManager) o0).lastChildCpuTime;
                    l4 = ((api.n.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    l2 = l2 + l4;
                    ((api.n.BatteryManager) o0).lastChildCpuTime = l2;
                    return o1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.n.BatteryManager) self).storage;
        ((api.p1.BatteryStatisticsStorage) o0).b();
        o0 = ((api.n.BatteryManager) self).bus;
        o1 = api.h3.StorageChanged.$allocate();
        o2 = api.o1.StorageKey.BatteryStatistics;
        ((api.h3.StorageChanged) o1).$init(o2);
        o2 = api.h3.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        ((api.p2.Bus) o0).b(o2, o1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n.BatteryManager) self).httpDataUsageMonitor;
        o1 = api.n.BatteryManager$e.$allocate();
        ((api.n.BatteryManager$e) o1).$init(self);
        ((api.T2.HttpDataUsage$d) o0).a(o1);
        return;
    }

    /** j(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void j(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n.BatteryManager) self).singleThread;
        o1 = api.n.BatteryManager$f.$allocate();
        ((api.n.BatteryManager$f) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** k(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V */
    public static void k(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(event, o0);
                    i0 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) event).getRemoteBytesSent();
                    l0 = (long) i0;
                    i2 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) event).getRemoteBytesReceived();
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    ((api.n.BatteryManager) self).l(l0);
                case 2:
                    l2 = 512000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = api.n.BatteryManager.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Bytes count is too huge, most likely this is a bug: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(event);
                    event = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).error(event);
                case 4:
                    return;
            }
        }
    }

    /** l(J)V */
    public static void l(Object self, long bytesTransmitted) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.n.BatteryManager) self).connectivityManager;
                        o0 = ((api.I2.ConnectivityManager) o0).getConnectivityState();
                        o0 = ((api.I2.ConnectivityState$f) o0).b();
                        o1 = api.n.BatteryManager$d.a;
                        i0 = ((api.java.lang.Enum) o0).ordinal();
                        i0 = ((int[]) o1)[i0];
                        i1 = 1;
                        if (i0 != i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.n.BatteryManager) self).wifiBytesTransmitted;
                        iA1 = (int) bytesTransmitted;
                        i0 = i0 + iA1;
                        ((api.n.BatteryManager) self).wifiBytesTransmitted = i0;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.n.BatteryManager) self).mobileBytesTransmitted;
                        iA1 = (int) bytesTransmitted;
                        i0 = i0 + iA1;
                        ((api.n.BatteryManager) self).mobileBytesTransmitted = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        iA1 = ((api.n.BatteryManager) self).wifiBytesTransmitted;
                        iA2 = 0x7d000;
                        if (iA1 > iA2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.n.BatteryManager) self).mobileBytesTransmitted;
                        if (iA1 <= iA2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.n.BatteryManager) self).n();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** m()Lp2/r; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.n.BatteryManager.q;
        o1 = "Request \'save statistics\' received";
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.n.BatteryManager) self).singleThread;
        o1 = api.n.BatteryManager$g.$allocate();
        ((api.n.BatteryManager$g) o1).$init(self);
        o0 = api.p2.WorkExecutor$P.a(o0, o1);
        return o0;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.n.BatteryManager.q;
        o1 = "Request \'save statistics\' received";
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.n.BatteryManager) self).singleThread;
        o1 = api.n.BatteryManager$h.$allocate();
        ((api.n.BatteryManager$h) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int foreground) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.n.BatteryManager) self).g(foreground);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.n.BatteryManager.q;
                    o0 = "Cannot calculate battery usage";
                    ((api.F2.Logger) oA1).warn(o0);
                    return;
                case 2:
                    o0 = api.n.BatteryManager.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Calculated battery usage: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(oA1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    o0 = ((api.n.BatteryManager) self).storage;
                    i1 = 48;
                    ((api.p1.BatteryStatisticsStorage) o0).a(i1, oA1);
                    oA1 = ((api.n.BatteryManager) self).bus;
                    o0 = api.h3.StorageChanged.$allocate();
                    o1 = api.o1.StorageKey.BatteryStatistics;
                    ((api.h3.StorageChanged) o0).$init(o1);
                    o1 = api.h3.StorageChanged.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.p2.Bus) oA1).b(o1, o0);
                    return;
            }
        }
    }

    /** p(J)V */
    public static void p(Object self, long delay) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n.BatteryManager) self).threading;
        o0 = ((api.p2.Threading) o0).getBackground();
        o1 = api.n.BatteryManager$i.$allocate();
        ((api.n.BatteryManager$i) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).d(delay, o1);
        return;
    }
}
