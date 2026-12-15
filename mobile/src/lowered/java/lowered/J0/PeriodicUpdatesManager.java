package lowered.J0;

/** PeriodicUpdatesManager.kt (J0.c) */
public final class PeriodicUpdatesManager {
    /** LJ0/c$b; */
    public static Object g;
    /** [LJ0/b; */
    public static Object[] h;
    /** [LJ0/b; */
    public static Object[] i;
    /** La1/a; */
    public Object settingsManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.J0.PeriodicUpdatesManager$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J0.PeriodicUpdatesManager$b) o0).$init(o1);
        api.J0.PeriodicUpdatesManager.g = o0;
        o0 = api.J0.PeriodicUpdateJobId.Filters;
        o1 = api.J0.PeriodicUpdateJobId.DnsFilters;
        o2 = api.J0.PeriodicUpdateJobId.Extension;
        o3 = api.J0.PeriodicUpdateJobId.Safebrowsing;
        o0 = new api.J0.PeriodicUpdateJobId[] {(api.J0.PeriodicUpdateJobId) o0, (api.J0.PeriodicUpdateJobId) o1, (api.J0.PeriodicUpdateJobId) o2, (api.J0.PeriodicUpdateJobId) o3};
        api.J0.PeriodicUpdatesManager.h = o0;
        o0 = api.J0.PeriodicUpdateJobId.ApplicationUpdate;
        o1 = api.J0.PeriodicUpdateJobId.CrLiteDbUpdate;
        o0 = new api.J0.PeriodicUpdateJobId[] {(api.J0.PeriodicUpdateJobId) o0, (api.J0.PeriodicUpdateJobId) o1};
        api.J0.PeriodicUpdatesManager.i = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LD1/a;Lm3/e;La1/a;LJ0/a;)V */
    public static void initialize(Object self, Object context, Object configurations, Object bus, Object settingsManager, Object jobFactory) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.Intrinsics.g(jobFactory, o0);
        configurations = ((api.D1.Configurations) configurations).b();
        ((api.L3.PeriodicJobManager) self).$init(context, configurations, jobFactory);
        ((api.J0.PeriodicUpdatesManager) self).settingsManager = settingsManager;
        o5 = api.J0.PeriodicUpdatesManager$a.$allocate();
        ((api.J0.PeriodicUpdatesManager$a) o5).$init(self);
        context = api.e4.StorageChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(context);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        return;
    }

    /** h()[LJ0/b; */
    public static Object h() throws Throwable {
        Object o0 = null;
        o0 = api.J0.PeriodicUpdatesManager.h;
        return o0;
    }

    /** i()[LJ0/b; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.J0.PeriodicUpdatesManager.i;
        return o0;
    }

    /** j(LJ0/c;Le4/b;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.J0.PeriodicUpdatesManager) arg1).k(arg2);
        return;
    }

    /** k(Le4/b;)V */
    public static void k(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.e4.StorageChanged) event).a();
                    o0 = api.z1.StorageKey.AutoUpdatePeriod;
                    if (event != o0) { block = 5; continue; }
                case 1:
                    event = ((api.J0.PeriodicUpdatesManager) self).settingsManager;
                    iA1 = ((api.a1.SettingsManager) event).getAutoUpdateEnabled();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    event = api.J0.PeriodicUpdatesManager.i;
                    o0 = api.J0.PeriodicUpdatesManager.h;
                    event = api.f7.i.t(event, o0);
                    event = bridge.Runtime.cast(event, api.J0.PeriodicUpdateJobId[].class);
                    block = 4; continue;
                case 3:
                    event = api.J0.PeriodicUpdatesManager.i;
                case 4:
                    i0 = java.lang.reflect.Array.getLength(event);
                    o0 = api.java.util.Arrays.copyOf(event, i0);
                    o0 = bridge.Runtime.cast(o0, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).c(o0);
                    i0 = java.lang.reflect.Array.getLength(event);
                    event = api.java.util.Arrays.copyOf(event, i0);
                    event = bridge.Runtime.cast(event, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).g(event);
                    block = 15; continue;
                case 5:
                    o0 = api.z1.StorageKey.AutoUpdateEnabled;
                    if (event != o0) { block = 9; continue; }
                case 6:
                    event = ((api.J0.PeriodicUpdatesManager) self).settingsManager;
                    iA1 = ((api.a1.SettingsManager) event).getAutoUpdateEnabled();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    event = api.J0.PeriodicUpdatesManager.h;
                    i0 = java.lang.reflect.Array.getLength(event);
                    event = api.java.util.Arrays.copyOf(event, i0);
                    event = bridge.Runtime.cast(event, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).g(event);
                    block = 15; continue;
                case 8:
                    event = api.J0.PeriodicUpdatesManager.h;
                    i0 = java.lang.reflect.Array.getLength(event);
                    event = api.java.util.Arrays.copyOf(event, i0);
                    event = bridge.Runtime.cast(event, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).c(event);
                    block = 15; continue;
                case 9:
                    o0 = api.z1.StorageKey.BrowsingSecurityRecommendedUpdateTime;
                    if (event != o0) { block = 13; continue; }
                case 10:
                    event = ((api.J0.PeriodicUpdatesManager) self).settingsManager;
                    iA1 = ((api.a1.SettingsManager) event).getAutoUpdateEnabled();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    event = api.L3.PeriodicJobManager.d;
                    event = ((api.L3.PeriodicJobManager$a) event).a();
                    o0 = "Next recommended update time for Browsing Security has been changed";
                    ((api.C3.Logger) event).debug(o0);
                    event = api.J0.PeriodicUpdateJobId.Safebrowsing;
                    o0 = new api.J0.PeriodicUpdateJobId[] {(api.J0.PeriodicUpdateJobId) event};
                    o0 = bridge.Runtime.cast(o0, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).c(o0);
                    event = new api.J0.PeriodicUpdateJobId[] {(api.J0.PeriodicUpdateJobId) event};
                    event = bridge.Runtime.cast(event, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).g(event);
                    block = 15; continue;
                case 13:
                    o0 = api.z1.StorageKey.CRLiteRecommendedUpdateTime;
                    if (event != o0) { block = 15; continue; }
                case 14:
                    event = api.L3.PeriodicJobManager.d;
                    event = ((api.L3.PeriodicJobManager$a) event).a();
                    o0 = "Next recommended update time for CRLite has been changed";
                    ((api.C3.Logger) event).debug(o0);
                    event = api.J0.PeriodicUpdateJobId.CrLiteDbUpdate;
                    o0 = new api.J0.PeriodicUpdateJobId[] {(api.J0.PeriodicUpdateJobId) event};
                    o0 = bridge.Runtime.cast(o0, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).c(o0);
                    event = new api.J0.PeriodicUpdateJobId[] {(api.J0.PeriodicUpdateJobId) event};
                    event = bridge.Runtime.cast(event, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) self).g(event);
                case 15:
                    return;
            }
        }
    }
}
