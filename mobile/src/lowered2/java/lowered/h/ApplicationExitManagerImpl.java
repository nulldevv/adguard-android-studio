package lowered.h;

/** ApplicationExitManagerImpl.kt (h.b) */
public final class ApplicationExitManagerImpl {
    /** Lh/b$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** Lp/a; */
    public Object batteryManager;
    /** LT0/g; */
    public Object protectionManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** LG/n; */
    public Object filteringLogManager;
    /** LG0/c; */
    public Object notificationManager;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.ApplicationExitManagerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.ApplicationExitManagerImpl$a) o0).$init(o1);
        api.h.ApplicationExitManagerImpl.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.h.ApplicationExitManagerImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.h.ApplicationExitManagerImpl.h = o0;
        return;
    }

    /** <init>(Lp/a;LT0/g;Lc1/n;LG/n;LG0/c;Lm3/N;)V */
    public static void initialize(Object self, Object batteryManager, Object protectionManager, Object statisticsManager, Object filteringLogManager, Object notificationManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "batteryManager";
        api.kotlin.jvm.internal.Intrinsics.g(batteryManager, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringLogManager, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(notificationManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.ApplicationExitManagerImpl) self).batteryManager = batteryManager;
        ((api.h.ApplicationExitManagerImpl) self).protectionManager = protectionManager;
        ((api.h.ApplicationExitManagerImpl) self).statisticsManager = statisticsManager;
        ((api.h.ApplicationExitManagerImpl) self).filteringLogManager = filteringLogManager;
        ((api.h.ApplicationExitManagerImpl) self).notificationManager = notificationManager;
        batteryManager = "application-exit";
        batteryManager = ((api.m3.Threading) threading).b(batteryManager);
        ((api.h.ApplicationExitManagerImpl) self).singleThread = batteryManager;
        return;
    }

    /** b(Lh/b;)Lp/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.h.ApplicationExitManagerImpl) arg1).batteryManager;
        return arg1;
    }

    /** c(Lh/b;)LG/n; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.h.ApplicationExitManagerImpl) arg1).filteringLogManager;
        return arg1;
    }

    /** d()LC3/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.h.ApplicationExitManagerImpl.h;
        return o0;
    }

    /** e(Lh/b;)LG0/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.h.ApplicationExitManagerImpl) arg1).notificationManager;
        return arg1;
    }

    /** f(Lh/b;)LT0/g; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.h.ApplicationExitManagerImpl) arg1).protectionManager;
        return arg1;
    }

    /** g(Lh/b;)Lc1/n; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.h.ApplicationExitManagerImpl) arg1).statisticsManager;
        return arg1;
    }

    /** a(Landroid/content/Context;)V */
    public static void a(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.h.ApplicationExitManagerImpl) self).singleThread;
        o1 = api.h.ApplicationExitManagerImpl$b.$allocate();
        ((api.h.ApplicationExitManagerImpl$b) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
