package lowered.p;

/** BatteryManager.kt (p.a) */
public final class BatteryManager {
    /** Lp/a$d; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** LA1/a; */
    public Object storage;
    /** Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public Object applicationLifecycleManager;
    /** LF3/e; */
    public Object connectivityManager;
    /** Lm3/e; */
    public Object bus;
    /** LQ3/d; */
    public Object httpDataUsageMonitor;
    /** Lm3/N; */
    public Object threading;
    /** Lq/a; */
    public Object powerProfilePropertiesCollector;
    public long userHz;
    /** Landroid/os/health/SystemHealthManager; */
    public Object systemHealthManager;
    public long lastCpuTime;
    public long lastChildCpuTime;
    public int mobileBytesTransmitted;
    public int wifiBytesTransmitted;
    public double jiffyMillis;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p.BatteryManager$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p.BatteryManager$d) o0).$init(o1);
        api.p.BatteryManager.p = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.p.BatteryManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.p.BatteryManager.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LA1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LF3/e;Lm3/e;LQ3/d;Lm3/N;)V */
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
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "storage";
                    api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
                    o0 = "applicationLifecycleManager";
                    api.kotlin.jvm.internal.Intrinsics.g(applicationLifecycleManager, o0);
                    o0 = "connectivityManager";
                    api.kotlin.jvm.internal.Intrinsics.g(connectivityManager, o0);
                    o0 = "bus";
                    api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
                    o0 = "httpDataUsageMonitor";
                    api.kotlin.jvm.internal.Intrinsics.g(httpDataUsageMonitor, o0);
                    o0 = "threading";
                    api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.p.BatteryManager) self).storage = storage;
                    ((api.p.BatteryManager) self).applicationLifecycleManager = applicationLifecycleManager;
                    ((api.p.BatteryManager) self).connectivityManager = connectivityManager;
                    ((api.p.BatteryManager) self).bus = bus;
                    ((api.p.BatteryManager) self).httpDataUsageMonitor = httpDataUsageMonitor;
                    ((api.p.BatteryManager) self).threading = threading;
                    iA2 = api.android.system.OsConstants._SC_CLK_TCK;
                    lA2 = api.android.system.Os.sysconf(iA2);
                    ((api.p.BatteryManager) self).userHz = lA2;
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
                    ((api.p.BatteryManager) self).systemHealthManager = connectivityManager;
                    lA2 = Double.doubleToRawLongBits((double) lA2);
                    l0 = 4652007308841189376L;
                    lA2 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA2) / Double.longBitsToDouble(l0));
                    ((api.p.BatteryManager) self).jiffyMillis = Double.longBitsToDouble(lA2);
                    storage = "battery-manager";
                    storage = ((api.m3.Threading) threading).b(storage);
                    ((api.p.BatteryManager) self).singleThread = storage;
                    o5 = api.p.BatteryManager$a.$allocate();
                    ((api.p.BatteryManager$a) o5).$init(self);
                    storage = api.com.adguard.android.management.ApplicationLifecycleManager$b.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(storage);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 1;
                    o0 = bus;
                    ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
                case 4:
                    try {
                        storage = api.android.content.res.Resources.getSystem();
                        applicationLifecycleManager = "power_profile";
                        connectivityManager = "xml";
                        bus = "android";
                        iA2 = ((api.android.content.res.Resources) storage).getIdentifier(applicationLifecycleManager, connectivityManager, bus);
                        applicationLifecycleManager = api.q.PowerProfileXmlPropertiesCollector.$allocate();
                        ((api.q.PowerProfileXmlPropertiesCollector) applicationLifecycleManager).$init(context, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    context = api.p.BatteryManager.q;
                    storage = "Failed to create PowerProfileProxy, using fallback instead";
                    ((api.C3.Logger) context).warn(storage);
                    applicationLifecycleManager = api.q.PowerProfilePropertiesFallbackCollector.$allocate();
                    ((api.q.PowerProfilePropertiesFallbackCollector) applicationLifecycleManager).$init();
                case 7:
                    ((api.p.BatteryManager) self).powerProfilePropertiesCollector = applicationLifecycleManager;
                    ((api.p.BatteryManager) self).q();
                    context = ((api.p.BatteryManager) self).threading;
                    context = ((api.m3.Threading) context).getBackground();
                    storage = api.p.BatteryManager$b.$allocate();
                    ((api.p.BatteryManager$b) storage).$init(self);
                    lA3 = 600000L;
                    ((api.m3.WorkExecutor$P) context).a(lA3, storage);
                    return;
            }
        }
    }

    /** a(Lp/a;)Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.p.BatteryManager) arg1).applicationLifecycleManager;
        return arg1;
    }

    /** b(Lp/a;Ljava/util/Date;Ljava/util/Date;)Lp/b; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.p.BatteryManager) arg1).l(arg2, arg3);
        return arg1;
    }

    /** c(Lp/a;)Lm3/e; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.p.BatteryManager) arg1).bus;
        return arg1;
    }

    /** d(Lp/a;Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.p.BatteryManager) arg1).r(arg2);
        return;
    }

    /** e(Lp/a;J)V */
    public static void e(Object arg1, long arg2) throws Throwable {
        ((api.p.BatteryManager) arg1).u(arg2);
        return;
    }

    /** f(Lp/a;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.p.BatteryManager) arg1).y(arg2);
        return;
    }

    /** g(Lp/a;J)V */
    public static void g(Object arg1, long arg2) throws Throwable {
        ((api.p.BatteryManager) arg1).z(arg2);
        return;
    }

    /** A(JJJJ)D */
    public static double A(Object self, long cpuTime, long foregroundCpuTime, long mobileBytes, long wifiBytes) throws Throwable {
        Object o0 = null;
        int i2 = 0, iA5 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        o0 = ((api.p.BatteryManager) self).powerProfilePropertiesCollector;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfilePropertiesCollector) o0).b());
        cpuTime = Double.doubleToRawLongBits((double) cpuTime);
        cpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(cpuTime) * Double.longBitsToDouble(l0));
        i2 = 3600;
        l2 = Double.doubleToRawLongBits((double) i2);
        cpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(cpuTime) / Double.longBitsToDouble(l2));
        l4 = 0L;
        cpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(cpuTime) + Double.longBitsToDouble(l4));
        foregroundCpuTime = Double.doubleToRawLongBits((double) foregroundCpuTime);
        foregroundCpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(foregroundCpuTime) * Double.longBitsToDouble(l0));
        foregroundCpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(foregroundCpuTime) / Double.longBitsToDouble(l2));
        cpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(cpuTime) + Double.longBitsToDouble(foregroundCpuTime));
        foregroundCpuTime = Double.doubleToRawLongBits((double) mobileBytes);
        mobileBytes = Double.doubleToRawLongBits(((api.p.BatteryManager) self).n());
        foregroundCpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(foregroundCpuTime) * Double.longBitsToDouble(mobileBytes));
        iA5 = 500;
        mobileBytes = Double.doubleToRawLongBits((double) iA5);
        foregroundCpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(foregroundCpuTime) / Double.longBitsToDouble(mobileBytes));
        cpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(cpuTime) + Double.longBitsToDouble(foregroundCpuTime));
        foregroundCpuTime = Double.doubleToRawLongBits((double) wifiBytes);
        wifiBytes = Double.doubleToRawLongBits(((api.p.BatteryManager) self).p());
        foregroundCpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(foregroundCpuTime) * Double.longBitsToDouble(wifiBytes));
        foregroundCpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(foregroundCpuTime) / Double.longBitsToDouble(mobileBytes));
        cpuTime = Double.doubleToRawLongBits(Double.longBitsToDouble(cpuTime) + Double.longBitsToDouble(foregroundCpuTime));
        return Double.longBitsToDouble(cpuTime);
    }

    /** h(Lp/c;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p.BatteryManager.q;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.p.BatteryManager) self).systemHealthManager;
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
                    ((api.C3.Logger) o0).error(o3, o2);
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
                    l2 = Double.doubleToRawLongBits(((api.p.BatteryManager) self).jiffyMillis);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    ((api.p.BatteryUsageStatHistoryItem) arg1).setCpuTime(l0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** i(Lp/c;Lp/b;)V */
    public static void i(Object self, Object item, Object batteryUsage) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p.BatteryUsageStatHistoryItem) item).getForeground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.p.BatteryUsage) batteryUsage).getProcessForegroundCpuTime();
                    l2 = ((api.p.BatteryUsageStatHistoryItem) item).getCpuTime();
                    l0 = l0 + l2;
                    ((api.p.BatteryUsage) batteryUsage).setProcessForegroundCpuTime(l0);
                    l0 = ((api.p.BatteryUsage) batteryUsage).getChildForegroundCpuTime();
                    l2 = ((api.p.BatteryUsageStatHistoryItem) item).getChildCpuTime();
                    l0 = l0 + l2;
                    ((api.p.BatteryUsage) batteryUsage).setChildForegroundCpuTime(l0);
                    block = 3; continue;
                case 2:
                    l0 = ((api.p.BatteryUsage) batteryUsage).getProcessBackgroundCpuTime();
                    l2 = ((api.p.BatteryUsageStatHistoryItem) item).getCpuTime();
                    l0 = l0 + l2;
                    ((api.p.BatteryUsage) batteryUsage).setProcessBackgroundCpuTime(l0);
                    l0 = ((api.p.BatteryUsage) batteryUsage).getChildBackgroundCpuTime();
                    l2 = ((api.p.BatteryUsageStatHistoryItem) item).getChildCpuTime();
                    l0 = l0 + l2;
                    ((api.p.BatteryUsage) batteryUsage).setChildBackgroundCpuTime(l0);
                case 3:
                    l0 = ((api.p.BatteryUsage) batteryUsage).getMobileBytesTransmitted();
                    l2 = ((api.p.BatteryUsageStatHistoryItem) item).getMobileBytesTransmitted();
                    l0 = l0 + l2;
                    ((api.p.BatteryUsage) batteryUsage).setMobileBytesTransmitted(l0);
                    l0 = ((api.p.BatteryUsage) batteryUsage).getWifiBytesTransmitted();
                    l2 = ((api.p.BatteryUsageStatHistoryItem) item).getWifiBytesTransmitted();
                    l0 = l0 + l2;
                    ((api.p.BatteryUsage) batteryUsage).setWifiBytesTransmitted(l0);
                    return;
            }
        }
    }

    /** j(Z)Lp/c; */
    public static Object j(Object self, int foreground) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i14 = 0, i16 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o15 = api.p.BatteryUsageStatHistoryItem.$allocate();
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
                    ((api.p.BatteryUsageStatHistoryItem) o1).$init(i2, i3, l4, l6, l8, l10, l12, i14, o15);
                    i1 = foreground;
                    ((api.p.BatteryUsageStatHistoryItem) o0).setForeground(i1);
                    i1 = api.android.os.Process.myPid();
                    ((api.p.BatteryUsageStatHistoryItem) o0).setPid(i1);
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.p.BatteryUsageStatHistoryItem) o0).setTimestamp(l1);
                    o1 = o0;
                    o0 = self;
                    i2 = ((api.p.BatteryManager) o0).h(o1);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    return o1;
                case 2:
                    l2 = ((api.p.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    l4 = ((api.p.BatteryManager) o0).lastCpuTime;
                    i2 = Long.compare(l2, l4);
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    l2 = ((api.p.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    ((api.p.BatteryManager) o0).lastCpuTime = l2;
                    l2 = ((api.p.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    ((api.p.BatteryManager) o0).lastChildCpuTime = l2;
                case 4:
                    l2 = ((api.p.BatteryManager) o0).lastCpuTime;
                    l4 = 0L;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    l2 = ((api.p.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    ((api.p.BatteryManager) o0).lastCpuTime = l2;
                case 6:
                    l2 = ((api.p.BatteryManager) o0).lastChildCpuTime;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    l2 = ((api.p.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    ((api.p.BatteryManager) o0).lastChildCpuTime = l2;
                case 8:
                    l2 = ((api.p.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    l4 = ((api.p.BatteryManager) o0).lastCpuTime;
                    l2 = l2 - l4;
                    ((api.p.BatteryUsageStatHistoryItem) o1).setCpuTime(l2);
                    l2 = ((api.p.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    l4 = ((api.p.BatteryManager) o0).lastChildCpuTime;
                    l2 = l2 - l4;
                    ((api.p.BatteryUsageStatHistoryItem) o1).setChildCpuTime(l2);
                    i2 = ((api.p.BatteryManager) o0).wifiBytesTransmitted;
                    l2 = (long) i2;
                    ((api.p.BatteryUsageStatHistoryItem) o1).setWifiBytesTransmitted(l2);
                    i2 = ((api.p.BatteryManager) o0).mobileBytesTransmitted;
                    l2 = (long) i2;
                    ((api.p.BatteryUsageStatHistoryItem) o1).setMobileBytesTransmitted(l2);
                    i2 = 0;
                    o2 = null;
                    ((api.p.BatteryManager) o0).wifiBytesTransmitted = i2;
                    ((api.p.BatteryManager) o0).mobileBytesTransmitted = i2;
                    l2 = ((api.p.BatteryManager) o0).lastCpuTime;
                    l4 = ((api.p.BatteryUsageStatHistoryItem) o1).getCpuTime();
                    l2 = l2 + l4;
                    ((api.p.BatteryManager) o0).lastCpuTime = l2;
                    l2 = ((api.p.BatteryManager) o0).lastChildCpuTime;
                    l4 = ((api.p.BatteryUsageStatHistoryItem) o1).getChildCpuTime();
                    l2 = l2 + l4;
                    ((api.p.BatteryManager) o0).lastChildCpuTime = l2;
                    return o1;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p.BatteryManager) self).storage;
        ((api.A1.BatteryStatisticsStorage) o0).b();
        o0 = ((api.p.BatteryManager) self).bus;
        o1 = api.e4.StorageChanged.$allocate();
        o2 = api.z1.StorageKey.BatteryStatistics;
        ((api.e4.StorageChanged) o1).$init(o2);
        o2 = api.e4.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        ((api.m3.Bus$e) o0).a(o2, o1);
        return;
    }

    /** l(Ljava/util/Date;Ljava/util/Date;)Lp/b; */
    public static Object l(Object self, Object startTime, Object endTime) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o9 = null, o10 = null, o36 = null;
        int i1 = 0, i2 = 0, i35 = 0, i36 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o7 = api.p.BatteryUsage.$allocate();
                    o10 = o7;
                    i35 = 4095;
                    i36 = 0;
                    o36 = null;
                    l11 = 0L;
                    l13 = 0L;
                    l15 = 0L;
                    l17 = 0L;
                    l19 = 0L;
                    l21 = 0L;
                    l23 = 0L;
                    l25 = 0L;
                    l27 = 0L;
                    l29 = 0L;
                    l31 = 0L;
                    l33 = 0L;
                    ((api.p.BatteryUsage) o10).$init(l11, l13, l15, l17, l19, l21, l23, l25, l27, l29, Double.longBitsToDouble(l31), Double.longBitsToDouble(l33), i35, o36);
                    o0 = ((api.p.BatteryManager) self).getStatistics();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p.BatteryUsageStatHistoryItem.class);
                    l2 = ((api.java.util.Date) startTime).getTime();
                    l4 = ((api.java.util.Date) endTime).getTime();
                    l10 = ((api.p.BatteryUsageStatHistoryItem) o1).getTimestamp();
                    i2 = Long.compare(l2, l10);
                    if (i2 > 0) { block = 1; continue; }
                case 3:
                    i2 = Long.compare(l10, l4);
                    if (i2 >= 0) { block = 1; continue; }
                case 4:
                    ((api.p.BatteryManager) o9).i(o1, o7);
                    block = 1; continue;
                case 5:
                    l0 = ((api.p.BatteryUsage) o7).getProcessBackgroundCpuTime();
                    l2 = ((api.p.BatteryManager) o9).userHz;
                    l1 = l0 / l2;
                    l3 = ((api.p.BatteryUsage) o7).getChildBackgroundCpuTime();
                    l5 = ((api.p.BatteryManager) o9).userHz;
                    l10 = l3 / l5;
                    l3 = ((api.p.BatteryUsage) o7).getProcessForegroundCpuTime();
                    l5 = ((api.p.BatteryManager) o9).userHz;
                    l3 = l3 / l5;
                    l5 = ((api.p.BatteryUsage) o7).getChildForegroundCpuTimeSeconds();
                    l12 = ((api.p.BatteryManager) o9).userHz;
                    l12 = l5 / l12;
                    ((api.p.BatteryUsage) o7).setProcessBackgroundCpuTimeSeconds(l1);
                    ((api.p.BatteryUsage) o7).setChildBackgroundCpuTimeSeconds(l10);
                    ((api.p.BatteryUsage) o7).setProcessForegroundCpuTimeSeconds(l3);
                    ((api.p.BatteryUsage) o7).setChildForegroundCpuTimeSeconds(l12);
                    l5 = ((api.p.BatteryUsage) o7).getMobileBytesTransmitted();
                    l14 = ((api.p.BatteryUsage) o7).getWifiBytesTransmitted();
                    o0 = self;
                    o9 = o7;
                    l7 = l14;
                    l0 = Double.doubleToRawLongBits(((api.p.BatteryManager) o0).A(l1, l3, l5, l7));
                    ((api.p.BatteryUsage) o9).setProcessBatteryUsage(Double.longBitsToDouble(l0));
                    l5 = 0L;
                    l7 = 0L;
                    o0 = self;
                    l1 = l10;
                    l3 = l12;
                    l0 = Double.doubleToRawLongBits(((api.p.BatteryManager) o0).A(l1, l3, l5, l7));
                    ((api.p.BatteryUsage) o9).setChildBatteryUsage(Double.longBitsToDouble(l0));
                    return o9;
            }
        }
    }

    /** m()D */
    public static double getCapacity(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.p.BatteryManager) self).powerProfilePropertiesCollector;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfilePropertiesCollector) o0).a());
        return Double.longBitsToDouble(l0);
    }

    /** n()D */
    public static double n(Object self) throws Throwable {
        Object o0 = null;
        int i2 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        o0 = ((api.p.BatteryManager) self).powerProfilePropertiesCollector;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfilePropertiesCollector) o0).d());
        i2 = 3600;
        l2 = Double.doubleToRawLongBits((double) i2);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        l4 = 200000L;
        l4 = Double.doubleToRawLongBits((double) l4);
        i6 = 8;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        i6 = 2048;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** o()Ljava/util/List; */
    public static Object getStatistics(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p.BatteryManager) self).storage;
                    o0 = ((api.A1.BatteryStatisticsStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** p()D */
    public static double p(Object self) throws Throwable {
        Object o0 = null;
        int i2 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        o0 = ((api.p.BatteryManager) self).powerProfilePropertiesCollector;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfilePropertiesCollector) o0).c());
        i2 = 3600;
        l2 = Double.doubleToRawLongBits((double) i2);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        l4 = 1000000L;
        l4 = Double.doubleToRawLongBits((double) l4);
        i6 = 8;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        i6 = 2048;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.p.BatteryManager) self).httpDataUsageMonitor;
        o1 = api.p.BatteryManager$f.$allocate();
        ((api.p.BatteryManager$f) o1).$init(self);
        ((api.Q3.HttpDataUsage$d) o0).a(o1);
        return;
    }

    /** r(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void r(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.p.BatteryManager) self).singleThread;
        o1 = api.p.BatteryManager$g.$allocate();
        ((api.p.BatteryManager$g) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V */
    public static void s(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) event).getRemoteBytesSent();
                    l0 = (long) i0;
                    i2 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) event).getRemoteBytesReceived();
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    ((api.p.BatteryManager) self).u(l0);
                case 2:
                    l2 = 512000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = api.p.BatteryManager.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Bytes count is too huge, most likely this is a bug: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(event);
                    event = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(event);
                case 4:
                    return;
            }
        }
    }

    /** t(LL5/l;)Lp/b; */
    public static Object t(Object self, Object timeRange) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L, l2 = 0L;
        o0 = "timeRange";
        api.kotlin.jvm.internal.Intrinsics.g(timeRange, o0);
        o0 = api.java.util.Date.$allocate();
        l1 = ((api.L5.TimeRangeUnit$l) timeRange).c();
        ((api.java.util.Date) o0).$init(l1);
        o1 = api.java.util.Date.$allocate();
        l2 = ((api.L5.TimeRangeUnit$l) timeRange).e();
        ((api.java.util.Date) o1).$init(l2);
        timeRange = ((api.p.BatteryManager) self).l(o0, o1);
        return timeRange;
    }

    /** u(J)V */
    public static void u(Object self, long bytesTransmitted) throws Throwable {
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
                        o0 = ((api.p.BatteryManager) self).connectivityManager;
                        o0 = ((api.F3.ConnectivityManager) o0).getConnectivityState();
                        o0 = ((api.F3.ConnectivityState$f) o0).b();
                        o1 = api.p.BatteryManager$e.a;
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
                        i0 = ((api.p.BatteryManager) self).wifiBytesTransmitted;
                        iA1 = (int) bytesTransmitted;
                        i0 = i0 + iA1;
                        ((api.p.BatteryManager) self).wifiBytesTransmitted = i0;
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
                        i0 = ((api.p.BatteryManager) self).mobileBytesTransmitted;
                        iA1 = (int) bytesTransmitted;
                        i0 = i0 + iA1;
                        ((api.p.BatteryManager) self).mobileBytesTransmitted = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        iA1 = ((api.p.BatteryManager) self).wifiBytesTransmitted;
                        iA2 = 0x7d000;
                        if (iA1 > iA2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.p.BatteryManager) self).mobileBytesTransmitted;
                        if (iA1 <= iA2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.p.BatteryManager) self).x();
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

    /** v(Ljava/util/Date;Ljava/util/Date;)V */
    public static void v(Object self, Object startTime, Object endTime) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "startTime";
        api.kotlin.jvm.internal.Intrinsics.g(startTime, o0);
        o0 = "endTime";
        api.kotlin.jvm.internal.Intrinsics.g(endTime, o0);
        o0 = ((api.p.BatteryManager) self).singleThread;
        o1 = api.p.BatteryManager$h.$allocate();
        ((api.p.BatteryManager$h) o1).$init(endTime, self, startTime);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w()Lm3/s; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p.BatteryManager.q;
        o1 = "Request \'save statistics\' received";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.p.BatteryManager) self).singleThread;
        o1 = api.p.BatteryManager$i.$allocate();
        ((api.p.BatteryManager$i) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        return o0;
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p.BatteryManager.q;
        o1 = "Request \'save statistics\' received";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.p.BatteryManager) self).singleThread;
        o1 = api.p.BatteryManager$j.$allocate();
        ((api.p.BatteryManager$j) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int foreground) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.p.BatteryManager) self).j(foreground);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.p.BatteryManager.q;
                    o0 = "Cannot calculate battery usage";
                    ((api.C3.Logger) oA1).warn(o0);
                    return;
                case 2:
                    o0 = api.p.BatteryManager.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Calculated battery usage: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(oA1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.p.BatteryManager) self).storage;
                    i1 = 48;
                    ((api.A1.BatteryStatisticsStorage) o0).c(i1, oA1);
                    oA1 = ((api.p.BatteryManager) self).bus;
                    o0 = api.e4.StorageChanged.$allocate();
                    o1 = api.z1.StorageKey.BatteryStatistics;
                    ((api.e4.StorageChanged) o0).$init(o1);
                    o1 = api.e4.StorageChanged.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) oA1).a(o1, o0);
                    return;
            }
        }
    }

    /** z(J)V */
    public static void z(Object self, long delay) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.p.BatteryManager) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.p.BatteryManager$k.$allocate();
        ((api.p.BatteryManager$k) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).a(delay, o1);
        return;
    }
}
