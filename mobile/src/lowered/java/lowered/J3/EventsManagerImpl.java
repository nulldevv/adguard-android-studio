package lowered.J3;

/** EventsManagerImpl.kt (J3.u) */
public final class EventsManagerImpl {
    /** LJ3/u$b; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** LJ3/v; */
    public Object propertiesProvider;
    /** LJ3/s; */
    public Object dataSource;
    /** LJ3/x; */
    public Object sender;
    /** LK3/d; */
    public Object experimentSource;
    /** Lm3/L; */
    public Object processingThread;
    /** Lm3/L; */
    public Object senderThread;
    /** Lu3/a; */
    public Object propertiesModel;
    public boolean sessionStartRequested;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.J3.EventsManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J3.EventsManagerImpl$b) o0).$init(o1);
        api.J3.EventsManagerImpl.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.J3.EventsManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.J3.EventsManagerImpl.j = o0;
        return;
    }

    /** <init>(LJ3/v;LJ3/s;LJ3/x;LK3/d;Lm3/L;Lm3/L;Lu3/a;)V */
    public static void initialize(Object self, Object propertiesProvider, Object dataSource, Object sender, Object experimentSource, Object processingThread, Object senderThread, Object propertiesModel) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.J3.EventsManagerImpl) self).propertiesProvider = propertiesProvider;
        ((api.J3.EventsManagerImpl) self).dataSource = dataSource;
        ((api.J3.EventsManagerImpl) self).sender = sender;
        ((api.J3.EventsManagerImpl) self).experimentSource = experimentSource;
        ((api.J3.EventsManagerImpl) self).processingThread = processingThread;
        ((api.J3.EventsManagerImpl) self).senderThread = senderThread;
        ((api.J3.EventsManagerImpl) self).propertiesModel = propertiesModel;
        dataSource = api.J3.EventsManagerImpl$a.$allocate();
        ((api.J3.EventsManagerImpl$a) dataSource).$init(self);
        ((api.J3.EventsPropertiesProvider) propertiesProvider).c(dataSource);
        propertiesProvider = api.J3.EventPropertiesRecalculationType.Init;
        ((api.J3.EventsManagerImpl) self).t(propertiesProvider);
        return;
    }

    /** <init>(LJ3/v;LJ3/s;LJ3/x;Lm3/N;LK3/d;)V */
    public static void initialize$2(Object self, Object propertiesProvider, Object dataSource, Object arg3, Object threading, Object experimentSource) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "propertiesProvider";
        api.kotlin.jvm.internal.Intrinsics.g(propertiesProvider, o0);
        o0 = "dataSource";
        api.kotlin.jvm.internal.Intrinsics.g(dataSource, o0);
        o0 = "sender";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "events-manager";
        o6 = ((api.m3.Threading) threading).b(o0);
        o0 = "events-sender";
        o7 = ((api.m3.Threading) threading).b(o0);
        o8 = api.u3.BaseDataModel.$allocate();
        o0 = "data-model-calculate-event-properties";
        threading = ((api.m3.Threading) threading).b(o0);
        o0 = "event-properties";
        ((api.u3.BaseDataModel) o8).$init(o0, threading);
        o1 = self;
        o2 = propertiesProvider;
        o3 = dataSource;
        o4 = arg3;
        o5 = experimentSource;
        ((api.J3.EventsManagerImpl) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        return;
    }

    /** d(LJ3/u;LJ3/b;LJ3/h;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.J3.EventsManagerImpl) arg1).r(arg2, arg3);
        return;
    }

    /** e()LJ3/u$b; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.J3.EventsManagerImpl.i;
        return o0;
    }

    /** f(LJ3/u;)LJ3/s; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).dataSource;
        return arg1;
    }

    /** g()LC3/n; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.J3.EventsManagerImpl.j;
        return o0;
    }

    /** h(LJ3/u;)Lm3/L; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).processingThread;
        return arg1;
    }

    /** i(LJ3/u;)Lu3/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).propertiesModel;
        return arg1;
    }

    /** j(LJ3/u;)LJ3/v; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).propertiesProvider;
        return arg1;
    }

    /** k(LJ3/u;)LJ3/x; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).sender;
        return arg1;
    }

    /** l(LJ3/u;)Lm3/L; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).senderThread;
        return arg1;
    }

    /** m(LJ3/u;Z)LJ3/u$c; */
    public static Object m(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).s(arg2);
        return arg1;
    }

    /** n(LJ3/u;LJ3/j;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.J3.EventsManagerImpl) arg1).t(arg2);
        return;
    }

    /** o(LJ3/u;LJ3/u$c;)LK3/i; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.J3.EventsManagerImpl) arg1).u(arg2);
        return arg1;
    }

    /** q(LJ3/u;LJ3/b;LJ3/h;ILjava/lang/Object;)LJ3/c; */
    public static Object q(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    arg1 = ((api.J3.EventsManagerImpl) arg1).p(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J3.EventsManagerImpl) self).processingThread;
        o1 = api.J3.EventsManagerImpl$h.$allocate();
        ((api.J3.EventsManagerImpl$h) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** b(LJ3/h;)V */
    public static void b(Object self, Object pageView) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "pageView";
        api.kotlin.jvm.internal.Intrinsics.g(pageView, o0);
        o0 = ((api.J3.EventsManagerImpl) self).processingThread;
        o1 = api.J3.EventsManagerImpl$f.$allocate();
        ((api.J3.EventsManagerImpl$f) o1).$init(self, pageView);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** c(LJ3/b;)V */
    public static void c(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.g(event, o0);
        o0 = ((api.J3.EventsManagerImpl) self).processingThread;
        o1 = api.J3.EventsManagerImpl$e.$allocate();
        ((api.J3.EventsManagerImpl$e) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p(LJ3/b;LJ3/h;)LJ3/c; */
    public static Object p(Object self, Object event, Object pageView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J3.EventsManagerImpl) self).propertiesModel;
                    o0 = ((api.u3.BaseDataModel) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.J3.EventPropertiesBundle.class);
                    o9 = api.J3.EventInfo.$allocate();
                    o1 = ((api.J3.EventsManagerImpl) self).dataSource;
                    o2 = ((api.J3.EventsDataSource) o1).c();
                    o1 = ((api.J3.EventsManagerImpl) self).dataSource;
                    o3 = ((api.J3.EventsDataSource) o1).g();
                    o1 = ((api.J3.EventsManagerImpl) self).dataSource;
                    o4 = ((api.J3.EventsDataSource) o1).getVersion();
                    o1 = ((api.J3.EventsManagerImpl) self).dataSource;
                    o5 = ((api.J3.EventsDataSource) o1).d();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.J3.EventsManagerImpl) self).v(o0);
                case 2:
                    o8 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o1 = o9;
                    o6 = pageView;
                    o7 = event;
                    ((api.J3.EventInfo) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o9;
            }
        }
    }

    /** r(LJ3/b;LJ3/h;)V */
    public static void r(Object self, Object event, Object pageView) throws Throwable {
        Object o0 = null;
        event = ((api.J3.EventsManagerImpl) self).p(event, pageView);
        pageView = ((api.J3.EventsManagerImpl) self).senderThread;
        o0 = api.J3.EventsManagerImpl$d.$allocate();
        ((api.J3.EventsManagerImpl$d) o0).$init(self, event);
        ((api.m3.WorkExecutor$P) pageView).d(o0);
        return;
    }

    /** s(Z)LJ3/u$c; */
    public static Object s(Object self, int checkPermissions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J3.EventsManagerImpl) self).experimentSource;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.J3.EventsManagerImpl) self).sessionStartRequested;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.J3.EventsManagerImpl.j;
                    o0 = "Session-start already requested in this process, skipping experiment resolution";
                    ((api.C3.Logger) oA1).debug(o0);
                    return o1;
                case 4:
                    if (checkPermissions == 0) { block = 7; continue; }
                case 5:
                    oA1 = ((api.J3.EventsManagerImpl) self).dataSource;
                    checkPermissions = ((api.J3.EventsDataSource) oA1).f();
                    if (checkPermissions != 0) { block = 7; continue; }
                case 6:
                    oA1 = api.J3.EventsManagerImpl.j;
                    o0 = "Telemetry disabled, skipping experiment resolution";
                    ((api.C3.Logger) oA1).debug(o0);
                    return o1;
                case 7:
                    checkPermissions = 1;
                    ((api.J3.EventsManagerImpl) self).sessionStartRequested = checkPermissions;
                    oA1 = ((api.K3.ExperimentSource) o0).b();
                    o2 = api.J3.EventsManagerImpl.j;
                    i3 = ((api.java.util.Map) oA1).size();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Requesting experiment resolution: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(oA1);
                    o5 = " (count=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = ")";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).info(o3);
                    o2 = api.J3.EventsManagerImpl$c.$allocate();
                    i3 = 3;
                    o1 = api.J3.EventsManagerImpl.q(self, o1, o1, i3, o1);
                    ((api.J3.EventsManagerImpl$c) o2).$init(o0, oA1, o1);
                    return o2;
            }
        }
    }

    /** t(LJ3/j;)V */
    public static void t(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J3.EventsManagerImpl) self).processingThread;
        o1 = api.J3.EventsManagerImpl$g.$allocate();
        ((api.J3.EventsManagerImpl$g) o1).$init(type, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u(LJ3/u$c;)LK3/i; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.J3.EventsManagerImpl) self).sender;
                        o1 = ((api.J3.EventsManagerImpl$c) arg1).a();
                        arg1 = ((api.J3.EventsManagerImpl$c) arg1).c();
                        arg1 = ((api.J3.EventsSender) o0).b(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = api.J3.EventsManagerImpl.j;
                    o1 = ((api.K3.SessionStartResponse$i) arg1).a();
                    i1 = ((api.java.util.Map) o1).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Session-start response: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = " version(s)";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.J3.EventsManagerImpl.j;
                    o1 = "Session-start request failed, using defaults";
                    ((api.C3.Logger) o0).error(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** v(LJ3/i;)LJ3/d; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o16 = api.J3.EventInfoProperties.$allocate();
                    o1 = ((api.J3.EventsManagerImpl) o0).dataSource;
                    o2 = ((api.J3.EventsDataSource) o1).a();
                    o1 = ((api.J3.EventsManagerImpl) o0).dataSource;
                    o3 = ((api.J3.EventsDataSource) o1).b();
                    o4 = ((api.J3.EventPropertiesBundle) arg1).getLoggedIn();
                    o5 = ((api.J3.EventPropertiesBundle) arg1).getLicenseStatus();
                    o6 = ((api.J3.EventPropertiesBundle) arg1).getSubscriptionDuration();
                    o1 = ((api.J3.EventsManagerImpl) o0).dataSource;
                    o7 = ((api.J3.EventsDataSource) o1).e();
                    o8 = ((api.J3.EventPropertiesBundle) arg1).getAppExclusions();
                    o9 = ((api.J3.EventPropertiesBundle) arg1).getWebsiteExclusions();
                    o10 = ((api.J3.EventPropertiesBundle) arg1).getKillSwitch();
                    o11 = ((api.J3.EventPropertiesBundle) arg1).getRetentionCohort();
                    o12 = ((api.J3.EventPropertiesBundle) arg1).getOperatingMode();
                    o1 = ((api.J3.EventsManagerImpl) o0).experimentSource;
                    i13 = 0;
                    o13 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i14 = 1;
                    o1 = ((api.K3.ExperimentSource) o1).a(i14);
                    o14 = o1;
                    block = 3; continue;
                case 2:
                    o14 = o13;
                case 3:
                    o1 = ((api.J3.EventsManagerImpl) o0).experimentSource;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i15 = 2;
                    o1 = ((api.K3.ExperimentSource) o1).a(i15);
                    o15 = o1;
                    block = 6; continue;
                case 5:
                    o15 = o13;
                case 6:
                    o1 = ((api.J3.EventsManagerImpl) o0).experimentSource;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i13 = 3;
                    o1 = ((api.K3.ExperimentSource) o1).a(i13);
                    o17 = o1;
                    block = 9; continue;
                case 8:
                    o17 = o13;
                case 9:
                    o1 = o16;
                    o13 = o14;
                    o14 = o15;
                    o15 = o17;
                    ((api.J3.EventInfoProperties) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    return o16;
            }
        }
    }
}
