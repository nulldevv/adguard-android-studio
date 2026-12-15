package lowered.M2;

/** EventsManagerImpl.kt (M2.t) */
public final class EventsManagerImpl {
    /** LM2/t$b; */
    public static Object i;
    /** LF2/n; */
    public static Object j;
    /** LM2/u; */
    public Object propertiesProvider;
    /** LM2/r; */
    public Object dataSource;
    /** LM2/w; */
    public Object sender;
    /** LN2/d; */
    public Object experimentSource;
    /** Lp2/K; */
    public Object processingThread;
    /** Lp2/K; */
    public Object senderThread;
    /** Lx2/a; */
    public Object propertiesModel;
    public boolean sessionStartRequested;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M2.EventsManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M2.EventsManagerImpl$b) o0).$init(o1);
        api.M2.EventsManagerImpl.i = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.M2.EventsManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.M2.EventsManagerImpl.j = o0;
        return;
    }

    /** <init>(LM2/u;LM2/r;LM2/w;LN2/d;Lp2/K;Lp2/K;Lx2/a;)V */
    public static void initialize(Object self, Object propertiesProvider, Object dataSource, Object sender, Object experimentSource, Object processingThread, Object senderThread, Object propertiesModel) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M2.EventsManagerImpl) self).propertiesProvider = propertiesProvider;
        ((api.M2.EventsManagerImpl) self).dataSource = dataSource;
        ((api.M2.EventsManagerImpl) self).sender = sender;
        ((api.M2.EventsManagerImpl) self).experimentSource = experimentSource;
        ((api.M2.EventsManagerImpl) self).processingThread = processingThread;
        ((api.M2.EventsManagerImpl) self).senderThread = senderThread;
        ((api.M2.EventsManagerImpl) self).propertiesModel = propertiesModel;
        dataSource = api.M2.EventsManagerImpl$a.$allocate();
        ((api.M2.EventsManagerImpl$a) dataSource).$init(self);
        ((api.M2.EventsPropertiesProvider) propertiesProvider).c(dataSource);
        propertiesProvider = api.M2.EventPropertiesRecalculationType.Init;
        ((api.M2.EventsManagerImpl) self).s(propertiesProvider);
        return;
    }

    /** <init>(LM2/u;LM2/r;LM2/w;Lp2/M;LN2/d;)V */
    public static void initialize$2(Object self, Object propertiesProvider, Object dataSource, Object arg3, Object threading, Object experimentSource) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "propertiesProvider";
        api.kotlin.jvm.internal.Intrinsics.f(propertiesProvider, o0);
        o0 = "dataSource";
        api.kotlin.jvm.internal.Intrinsics.f(dataSource, o0);
        o0 = "sender";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "events-manager";
        o6 = ((api.p2.Threading) threading).b(o0);
        o0 = "events-sender";
        o7 = ((api.p2.Threading) threading).b(o0);
        o8 = api.x2.BaseDataModel.$allocate();
        o0 = "data-model-calculate-event-properties";
        threading = ((api.p2.Threading) threading).b(o0);
        o0 = "event-properties";
        ((api.x2.BaseDataModel) o8).$init(o0, threading);
        o1 = self;
        o2 = propertiesProvider;
        o3 = dataSource;
        o4 = arg3;
        o5 = experimentSource;
        ((api.M2.EventsManagerImpl) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        return;
    }

    /** c(LM2/t;LM2/b;LM2/g;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.M2.EventsManagerImpl) arg1).q(arg2, arg3);
        return;
    }

    /** d()LM2/t$b; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.M2.EventsManagerImpl.i;
        return o0;
    }

    /** e(LM2/t;)LM2/r; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).dataSource;
        return arg1;
    }

    /** f()LF2/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.M2.EventsManagerImpl.j;
        return o0;
    }

    /** g(LM2/t;)Lp2/K; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).processingThread;
        return arg1;
    }

    /** h(LM2/t;)Lx2/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).propertiesModel;
        return arg1;
    }

    /** i(LM2/t;)LM2/u; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).propertiesProvider;
        return arg1;
    }

    /** j(LM2/t;)LM2/w; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).sender;
        return arg1;
    }

    /** k(LM2/t;)Lp2/K; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).senderThread;
        return arg1;
    }

    /** l(LM2/t;Z)LM2/t$c; */
    public static Object l(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).r(arg2);
        return arg1;
    }

    /** m(LM2/t;LM2/i;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.M2.EventsManagerImpl) arg1).s(arg2);
        return;
    }

    /** n(LM2/t;LM2/t$c;)LN2/i; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M2.EventsManagerImpl) arg1).t(arg2);
        return arg1;
    }

    /** p(LM2/t;LM2/b;LM2/g;ILjava/lang/Object;)LM2/c; */
    public static Object p(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    arg1 = ((api.M2.EventsManagerImpl) arg1).o(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M2.EventsManagerImpl) self).processingThread;
        o1 = api.M2.EventsManagerImpl$g.$allocate();
        ((api.M2.EventsManagerImpl$g) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** b(LM2/b;)V */
    public static void b(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.f(event, o0);
        o0 = ((api.M2.EventsManagerImpl) self).processingThread;
        o1 = api.M2.EventsManagerImpl$e.$allocate();
        ((api.M2.EventsManagerImpl$e) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** o(LM2/b;LM2/g;)LM2/c; */
    public static Object o(Object self, Object event, Object pageView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M2.EventsManagerImpl) self).propertiesModel;
                    o0 = ((api.x2.BaseDataModel) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.M2.EventPropertiesBundle.class);
                    o9 = api.M2.EventInfo.$allocate();
                    o1 = ((api.M2.EventsManagerImpl) self).dataSource;
                    o2 = ((api.M2.EventsDataSource) o1).f();
                    o1 = ((api.M2.EventsManagerImpl) self).dataSource;
                    o3 = ((api.M2.EventsDataSource) o1).i();
                    o1 = ((api.M2.EventsManagerImpl) self).dataSource;
                    o4 = ((api.M2.EventsDataSource) o1).getVersion();
                    o1 = ((api.M2.EventsManagerImpl) self).dataSource;
                    o5 = ((api.M2.EventsDataSource) o1).g();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.M2.EventsManagerImpl) self).u(o0);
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
                    ((api.M2.EventInfo) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o9;
            }
        }
    }

    /** q(LM2/b;LM2/g;)V */
    public static void q(Object self, Object event, Object pageView) throws Throwable {
        Object o0 = null;
        event = ((api.M2.EventsManagerImpl) self).o(event, pageView);
        pageView = ((api.M2.EventsManagerImpl) self).senderThread;
        o0 = api.M2.EventsManagerImpl$d.$allocate();
        ((api.M2.EventsManagerImpl$d) o0).$init(self, event);
        ((api.p2.WorkExecutor$O) pageView).a(o0);
        return;
    }

    /** r(Z)LM2/t$c; */
    public static Object r(Object self, int checkPermissions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M2.EventsManagerImpl) self).experimentSource;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.M2.EventsManagerImpl) self).sessionStartRequested;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.M2.EventsManagerImpl.j;
                    o0 = "Session-start already requested in this process, skipping experiment resolution";
                    ((api.F2.Logger) oA1).debug(o0);
                    return o1;
                case 4:
                    if (checkPermissions == 0) { block = 7; continue; }
                case 5:
                    oA1 = ((api.M2.EventsManagerImpl) self).dataSource;
                    checkPermissions = ((api.M2.EventsDataSource) oA1).h();
                    if (checkPermissions != 0) { block = 7; continue; }
                case 6:
                    oA1 = api.M2.EventsManagerImpl.j;
                    o0 = "Telemetry disabled, skipping experiment resolution";
                    ((api.F2.Logger) oA1).debug(o0);
                    return o1;
                case 7:
                    checkPermissions = 1;
                    ((api.M2.EventsManagerImpl) self).sessionStartRequested = checkPermissions;
                    oA1 = ((api.N2.ExperimentSource) o0).c();
                    o2 = api.M2.EventsManagerImpl.j;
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
                    ((api.F2.Logger) o2).info(o3);
                    o2 = api.M2.EventsManagerImpl$c.$allocate();
                    i3 = 3;
                    o1 = api.M2.EventsManagerImpl.p(self, o1, o1, i3, o1);
                    ((api.M2.EventsManagerImpl$c) o2).$init(o0, oA1, o1);
                    return o2;
            }
        }
    }

    /** s(LM2/i;)V */
    public static void s(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M2.EventsManagerImpl) self).processingThread;
        o1 = api.M2.EventsManagerImpl$f.$allocate();
        ((api.M2.EventsManagerImpl$f) o1).$init(type, self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** t(LM2/t$c;)LN2/i; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.M2.EventsManagerImpl) self).sender;
                        o1 = ((api.M2.EventsManagerImpl$c) arg1).a();
                        arg1 = ((api.M2.EventsManagerImpl$c) arg1).c();
                        arg1 = ((api.M2.EventsSender) o0).b(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = api.M2.EventsManagerImpl.j;
                    o1 = ((api.N2.SessionStartResponse$i) arg1).a();
                    i1 = ((api.java.util.Map) o1).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Session-start response: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = " version(s)";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.M2.EventsManagerImpl.j;
                    o1 = "Session-start request failed, using defaults";
                    ((api.F2.Logger) o0).error(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** u(LM2/h;)LM2/d; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o16 = api.M2.EventInfoProperties.$allocate();
                    o1 = ((api.M2.EventsManagerImpl) o0).dataSource;
                    o2 = ((api.M2.EventsDataSource) o1).a();
                    o1 = ((api.M2.EventsManagerImpl) o0).dataSource;
                    o3 = ((api.M2.EventsDataSource) o1).b();
                    o4 = ((api.M2.EventPropertiesBundle) arg1).getLoggedIn();
                    o5 = ((api.M2.EventPropertiesBundle) arg1).getLicenseStatus();
                    o6 = ((api.M2.EventPropertiesBundle) arg1).getSubscriptionDuration();
                    o1 = ((api.M2.EventsManagerImpl) o0).dataSource;
                    o7 = ((api.M2.EventsDataSource) o1).e();
                    o8 = ((api.M2.EventPropertiesBundle) arg1).getAppExclusions();
                    o9 = ((api.M2.EventPropertiesBundle) arg1).getWebsiteExclusions();
                    o10 = ((api.M2.EventPropertiesBundle) arg1).getKillSwitch();
                    o11 = ((api.M2.EventPropertiesBundle) arg1).getRetentionCohort();
                    o12 = ((api.M2.EventPropertiesBundle) arg1).getOperatingMode();
                    o1 = ((api.M2.EventsManagerImpl) o0).experimentSource;
                    i13 = 0;
                    o13 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i14 = 1;
                    o1 = ((api.N2.ExperimentSource) o1).a(i14);
                    o14 = o1;
                    block = 3; continue;
                case 2:
                    o14 = o13;
                case 3:
                    o1 = ((api.M2.EventsManagerImpl) o0).experimentSource;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i15 = 2;
                    o1 = ((api.N2.ExperimentSource) o1).a(i15);
                    o15 = o1;
                    block = 6; continue;
                case 5:
                    o15 = o13;
                case 6:
                    o1 = ((api.M2.EventsManagerImpl) o0).experimentSource;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i13 = 3;
                    o1 = ((api.N2.ExperimentSource) o1).a(i13);
                    o17 = o1;
                    block = 9; continue;
                case 8:
                    o17 = o13;
                case 9:
                    o1 = o16;
                    o13 = o14;
                    o14 = o15;
                    o15 = o17;
                    ((api.M2.EventInfoProperties) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    return o16;
            }
        }
    }
}
