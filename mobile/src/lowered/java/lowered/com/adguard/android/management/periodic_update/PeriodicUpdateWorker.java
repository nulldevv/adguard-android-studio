package lowered.com.adguard.android.management.periodic_update;

/** PeriodicUpdateWorker.kt (com.adguard.android.management.periodic_update.PeriodicUpdateWorker) */
public final class PeriodicUpdateWorker {
    /** Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$a; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** Le7/g; */
    public Object updatesManager;
    /** Le7/g; */
    public Object jobFactory;
    /** Le7/g; */
    public Object connectivityManager;
    /** Le7/g; */
    public Object settingsManager;
    /** Le7/g; */
    public Object deviceScreenManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$a) o0).$init(o1);
        api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.p = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V */
    public static void initialize(Object self, Object context, Object workerParameters) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "workerParameters";
        api.kotlin.jvm.internal.Intrinsics.g(workerParameters, o0);
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).$init(context, workerParameters);
        context = api.v3.d.a;
        context = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$b.$allocate();
        iA2 = 0;
        workerParameters = null;
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$b) context).$init(workerParameters);
        context = api.e7.h.b(context);
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).updatesManager = context;
        context = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$c.$allocate();
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$c) context).$init(workerParameters);
        context = api.e7.h.b(context);
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).jobFactory = context;
        context = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$d.$allocate();
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$d) context).$init(workerParameters);
        context = api.e7.h.b(context);
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).connectivityManager = context;
        context = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$e.$allocate();
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$e) context).$init(workerParameters);
        context = api.e7.h.b(context);
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).settingsManager = context;
        context = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$f.$allocate();
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker$f) context).$init(workerParameters);
        context = api.e7.h.b(context);
        ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).deviceScreenManager = context;
        return;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).getSettingsManager();
                    i0 = ((api.a1.SettingsManager) o0).getUpdateOnlyViaWiFi();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).getConnectivityManager();
                    o0 = ((api.F3.ConnectivityManager) o0).getConnectivityState();
                    o0 = ((api.F3.ConnectivityState$f) o0).b();
                    o2 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.q;
                    o2 = "Periodic updates are allowed only via Wi-Fi";
                    ((api.C3.Logger) o0).info(o2);
                    return i1;
                case 3:
                    o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).getDeviceScreenManager();
                    i0 = ((api.G3.DeviceScreenStateAssistant) o0).isIdle();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.q;
                    o2 = "Periodic updates are allowed only when the device is idle";
                    ((api.C3.Logger) o0).info(o2);
                    return i1;
                case 5:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** c(LL3/a;)Landroidx/work/ListenableWorker$Result; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J0.PeriodicUpdateJobId.class);
        arg1 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).l(arg1);
        return arg1;
    }

    /** d()LL3/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).getJobFactory();
        return o0;
    }

    /** e(Ljava/util/Set;)LL3/a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).m(arg1);
        return arg1;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.W3.Respawner.a;
        o1 = ((api.androidx.work.ListenableWorker) self).getApplicationContext();
        o2 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o1 = api.G2.ContextExtensions.a(o1);
        ((api.W3.Respawner) o0).g(o1);
        return;
    }

    /** g()LF3/e; */
    public static Object getConnectivityManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).connectivityManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F3.ConnectivityManager.class);
        return o0;
    }

    /** h()LG3/a; */
    public static Object getDeviceScreenManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).deviceScreenManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G3.DeviceScreenStateAssistant.class);
        return o0;
    }

    /** i()LJ0/a; */
    public static Object getJobFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).jobFactory;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J0.PeriodicUpdateJobFactory.class);
        return o0;
    }

    /** j()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** k()LJ0/c; */
    public static Object getUpdatesManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).updatesManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J0.PeriodicUpdatesManager.class);
        return o0;
    }

    /** l(LJ0/b;)Landroidx/work/ListenableWorker$Result; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.q;
        o1 = ((api.androidx.work.ListenableWorker) self).getTags();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Periodic job was not found and will be cancelled. Tags: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o1 = ", resolved id: ";
        ((api.java.lang.StringBuilder) o2).append(o1);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).warn(arg1);
        arg1 = ((api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker) self).getUpdatesManager();
        o0 = ((api.androidx.work.ListenableWorker) self).getId();
        ((api.L3.PeriodicJobManager) arg1).d(o0);
        arg1 = api.androidx.work.ListenableWorker$Result.success();
        o0 = "success(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** m(Ljava/util/Set;)LJ0/b; */
    public static Object m(Object self, Object tags) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tags";
                    api.kotlin.jvm.internal.Intrinsics.g(tags, o0);
                    o0 = api.J0.PeriodicUpdateJobId.getEntries();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.J0.PeriodicUpdateJobId.class);
                    o3 = ((api.J0.PeriodicUpdateJobId) o3).getTag();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    i0 = ((api.java.util.Collection) tags).isEmpty();
                    i0 = i0 ^ 1;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    tags = o1;
                case 6:
                    if (tags == null) { block = 13; continue; }
                case 7:
                    tags = ((api.java.lang.Iterable) tags).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) tags).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) tags).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = ((api.java.util.Map) o2).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.J0.PeriodicUpdateJobId.class);
                    if (o0 == null) { block = 8; continue; }
                case 10:
                    o1 = o0;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = api.J0.PeriodicUpdateJobId.Unknown;
                case 14:
                    return o1;
            }
        }
    }
}
