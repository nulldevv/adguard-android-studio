package lowered.D0;

/** PeriodicUpdatesManager.kt (D0.c) */
public final class PeriodicUpdatesManager {
    /** LD0/c$b; */
    public static Object g;
    /** [LD0/b; */
    public static Object[] h;
    /** [LD0/b; */
    public static Object[] i;
    /** LU0/a; */
    public Object settingsManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.D0.PeriodicUpdatesManager$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D0.PeriodicUpdatesManager$b) o0).$init(o1);
        api.D0.PeriodicUpdatesManager.g = o0;
        o0 = api.D0.PeriodicUpdateJobId.Filters;
        o1 = api.D0.PeriodicUpdateJobId.DnsFilters;
        o2 = api.D0.PeriodicUpdateJobId.Extension;
        o3 = api.D0.PeriodicUpdateJobId.Safebrowsing;
        o0 = new api.D0.PeriodicUpdateJobId[] {(api.D0.PeriodicUpdateJobId) o0, (api.D0.PeriodicUpdateJobId) o1, (api.D0.PeriodicUpdateJobId) o2, (api.D0.PeriodicUpdateJobId) o3};
        api.D0.PeriodicUpdatesManager.h = o0;
        o0 = api.D0.PeriodicUpdateJobId.ApplicationUpdate;
        o1 = api.D0.PeriodicUpdateJobId.CrLiteDbUpdate;
        o0 = new api.D0.PeriodicUpdateJobId[] {(api.D0.PeriodicUpdateJobId) o0, (api.D0.PeriodicUpdateJobId) o1};
        api.D0.PeriodicUpdatesManager.i = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/a;Lp2/e;LU0/a;LD0/a;)V */
    public static void initialize(Object self, Object context, Object configurations, Object bus, Object settingsManager, Object jobFactory) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(configurations, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(settingsManager, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.Intrinsics.f(jobFactory, o0);
        configurations = ((api.s1.Configurations) configurations).b();
        ((api.O2.PeriodicJobManager) self).$init(context, configurations, jobFactory);
        ((api.D0.PeriodicUpdatesManager) self).settingsManager = settingsManager;
        o5 = api.D0.PeriodicUpdatesManager$a.$allocate();
        ((api.D0.PeriodicUpdatesManager$a) o5).$init(self);
        context = api.h3.StorageChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(context);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        return;
    }

    /** h()[LD0/b; */
    public static Object h() throws Throwable {
        Object o0 = null;
        o0 = api.D0.PeriodicUpdatesManager.h;
        return o0;
    }

    /** i()[LD0/b; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.D0.PeriodicUpdatesManager.i;
        return o0;
    }

    /** j(LD0/c;Lh3/b;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.D0.PeriodicUpdatesManager) arg1).k(arg2);
        return;
    }

    /** k(Lh3/b;)V */
    public static void k(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.h3.StorageChanged) event).a();
                    o0 = api.o1.StorageKey.AutoUpdatePeriod;
                    if (event != o0) { block = 5; continue; }
                case 1:
                    event = ((api.D0.PeriodicUpdatesManager) self).settingsManager;
                    iA1 = ((api.U0.SettingsManager) event).B();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    event = api.D0.PeriodicUpdatesManager.i;
                    o0 = api.D0.PeriodicUpdatesManager.h;
                    event = api.n6.i.t(event, o0);
                    event = bridge.Runtime.cast(event, api.D0.PeriodicUpdateJobId[].class);
                    block = 4; continue;
                case 3:
                    event = api.D0.PeriodicUpdatesManager.i;
                case 4:
                    i0 = java.lang.reflect.Array.getLength(event);
                    o0 = api.java.util.Arrays.copyOf$2(event, i0);
                    o0 = bridge.Runtime.cast(o0, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).c(o0);
                    i0 = java.lang.reflect.Array.getLength(event);
                    event = api.java.util.Arrays.copyOf$2(event, i0);
                    event = bridge.Runtime.cast(event, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).g(event);
                    block = 15; continue;
                case 5:
                    o0 = api.o1.StorageKey.AutoUpdateEnabled;
                    if (event != o0) { block = 9; continue; }
                case 6:
                    event = ((api.D0.PeriodicUpdatesManager) self).settingsManager;
                    iA1 = ((api.U0.SettingsManager) event).B();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    event = api.D0.PeriodicUpdatesManager.h;
                    i0 = java.lang.reflect.Array.getLength(event);
                    event = api.java.util.Arrays.copyOf$2(event, i0);
                    event = bridge.Runtime.cast(event, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).g(event);
                    block = 15; continue;
                case 8:
                    event = api.D0.PeriodicUpdatesManager.h;
                    i0 = java.lang.reflect.Array.getLength(event);
                    event = api.java.util.Arrays.copyOf$2(event, i0);
                    event = bridge.Runtime.cast(event, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).c(event);
                    block = 15; continue;
                case 9:
                    o0 = api.o1.StorageKey.BrowsingSecurityRecommendedUpdateTime;
                    if (event != o0) { block = 13; continue; }
                case 10:
                    event = ((api.D0.PeriodicUpdatesManager) self).settingsManager;
                    iA1 = ((api.U0.SettingsManager) event).B();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    event = api.O2.PeriodicJobManager.d;
                    event = ((api.O2.PeriodicJobManager$a) event).a();
                    o0 = "Next recommended update time for Browsing Security has been changed";
                    ((api.F2.Logger) event).debug(o0);
                    event = api.D0.PeriodicUpdateJobId.Safebrowsing;
                    o0 = new api.D0.PeriodicUpdateJobId[] {(api.D0.PeriodicUpdateJobId) event};
                    o0 = bridge.Runtime.cast(o0, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).c(o0);
                    event = new api.D0.PeriodicUpdateJobId[] {(api.D0.PeriodicUpdateJobId) event};
                    event = bridge.Runtime.cast(event, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).g(event);
                    block = 15; continue;
                case 13:
                    o0 = api.o1.StorageKey.CRLiteRecommendedUpdateTime;
                    if (event != o0) { block = 15; continue; }
                case 14:
                    event = api.O2.PeriodicJobManager.d;
                    event = ((api.O2.PeriodicJobManager$a) event).a();
                    o0 = "Next recommended update time for CRLite has been changed";
                    ((api.F2.Logger) event).debug(o0);
                    event = api.D0.PeriodicUpdateJobId.CrLiteDbUpdate;
                    o0 = new api.D0.PeriodicUpdateJobId[] {(api.D0.PeriodicUpdateJobId) event};
                    o0 = bridge.Runtime.cast(o0, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).c(o0);
                    event = new api.D0.PeriodicUpdateJobId[] {(api.D0.PeriodicUpdateJobId) event};
                    event = bridge.Runtime.cast(event, api.O2.JobId[].class);
                    ((api.O2.PeriodicJobManager) self).g(event);
                case 15:
                    return;
            }
        }
    }
}
