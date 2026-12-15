package lowered.K0;

/** ProcessManagerImpl.kt (K0.c) */
public final class ProcessManagerImpl {
    /** LK0/c$a; */
    public static Object b;
    /** LF2/n; */
    public static Object c;
    /** Landroid/content/Context; */
    public Object context;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K0.ProcessManagerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K0.ProcessManagerImpl$a) o0).$init(o1);
        api.K0.ProcessManagerImpl.b = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.K0.ProcessManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.K0.ProcessManagerImpl.c = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K0.ProcessManagerImpl) self).context = context;
        return;
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
                    o0 = ((api.K0.ProcessManagerImpl) self).context;
                    o1 = api.android.app.usage.UsageStatsManager.class;
                    o0 = api.androidx.core.content.ContextCompat.getSystemService(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.android.app.usage.UsageStatsManager.class);
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    packageName = api.K0.ProcessManagerImpl.c;
                    o0 = "Failed to get UsageStatsManager";
                    ((api.F2.Logger) packageName).debug(o0);
                    return i1;
                case 2:
                    i2 = ((api.android.app.usage.UsageStatsManager) o0).isAppInactive(packageName);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    i2 = i3;
                case 5:
                    i4 = 100;
                    if (i2 >= i4) { block = 14; continue; }
                case 6:
                    l4 = api.java.lang.System.currentTimeMillis();
                    l6 = (long) i2;
                    l8 = 30000L;
                    l6 = l6 * l8;
                    l4 = l4 - l6;
                    l6 = api.java.lang.System.currentTimeMillis();
                    i2 = i2 + 1;
                    l10 = (long) i2;
                    l10 = l10 * l8;
                    l6 = l6 - l10;
                    o4 = ((api.android.app.usage.UsageStatsManager) o0).queryEvents(l6, l4);
                    i5 = i3;
                case 7:
                    i6 = ((api.android.app.usage.UsageEvents) o4).hasNextEvent();
                    if (i6 == 0) { block = 13; continue; }
                case 8:
                    o6 = api.android.app.usage.UsageEvents$Event.$allocate();
                    ((api.android.app.usage.UsageEvents$Event) o6).$init();
                    i7 = ((api.android.app.usage.UsageEvents) o4).getNextEvent(o6);
                    if (i7 == 0) { block = 7; continue; }
                case 9:
                    i7 = ((api.android.app.usage.UsageEvents$Event) o6).getEventType();
                    if (i7 != i1) { block = 7; continue; }
                case 10:
                    o5 = ((api.android.app.usage.UsageEvents$Event) o6).getPackageName();
                    i5 = api.V7.o.x(packageName, o5, i1);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    i5 = i1;
                    block = 7; continue;
                case 13:
                    if (i5 == 0) { block = 5; continue; }
                case 14:
                    return i3;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.ProcessManagerImpl) self).context;
                    o1 = api.android.app.AppOpsManager.class;
                    o0 = api.androidx.core.content.ContextCompat.getSystemService(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.android.app.AppOpsManager.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.n2.AndroidVersion.a;
                    i2 = ((api.n2.AndroidVersion) o2).isAndroidQOrNewer();
                    o3 = "android:get_usage_stats";
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = api.android.os.Process.myUid();
                    o4 = ((api.K0.ProcessManagerImpl) self).context;
                    o4 = ((api.android.content.Context) o4).getPackageName();
                    i0 = api.K0.b.a(o0, o3, i2, o4);
                    block = 5; continue;
                case 4:
                    i2 = api.android.os.Process.myUid();
                    o4 = ((api.K0.ProcessManagerImpl) self).context;
                    o4 = ((api.android.content.Context) o4).getPackageName();
                    i0 = ((api.android.app.AppOpsManager) o0).checkOpNoThrow(o3, i2, o4);
                case 5:
                    i2 = 3;
                    i3 = 1;
                    if (i0 != i2) { block = 8; continue; }
                case 6:
                    o0 = ((api.K0.ProcessManagerImpl) self).context;
                    o2 = "android.permission.PACKAGE_USAGE_STATS";
                    i0 = ((api.android.content.Context) o0).checkCallingOrSelfPermission(o2);
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    i1 = i3;
                    block = 10; continue;
                case 8:
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 7; continue;
                case 10:
                    return i1;
            }
        }
    }
}
