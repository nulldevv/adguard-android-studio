package lowered.q3;

/** MigrationManagerImpl.kt (q3.i) */
public final class MigrationManagerImpl {
    /** Lq3/i$a; */
    public static Object i;
    /** LF2/n; */
    public static Object j;
    /** Lp2/e; */
    public Object bus;
    /** Lp3/a; */
    public Object ipcLocker;
    /** Lq3/j; */
    public Object migrationRequisite;
    /** Lq3/m; */
    public Object timeline;
    /** Lq3/f; */
    public Object hansel;
    /** Lq3/e; */
    public Object cleanSlateExecutor;
    /** Lp2/K; */
    public Object serial;
    /** Lq3/k; */
    public volatile Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q3.MigrationManagerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q3.MigrationManagerImpl$a) o0).$init(o1);
        api.q3.MigrationManagerImpl.i = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.q3.MigrationManagerImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.q3.MigrationManagerImpl.j = o0;
        return;
    }

    /** <init>(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/K;)V */
    public static void initialize(Object self, Object bus, Object ipcLocker, Object migrationRequisite, Object timeline, Object hansel, Object cleanSlateExecutor, Object serial) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q3.MigrationManagerImpl) self).bus = bus;
        ((api.q3.MigrationManagerImpl) self).ipcLocker = ipcLocker;
        ((api.q3.MigrationManagerImpl) self).migrationRequisite = migrationRequisite;
        ((api.q3.MigrationManagerImpl) self).timeline = timeline;
        ((api.q3.MigrationManagerImpl) self).hansel = hansel;
        ((api.q3.MigrationManagerImpl) self).cleanSlateExecutor = cleanSlateExecutor;
        ((api.q3.MigrationManagerImpl) self).serial = serial;
        return;
    }

    /** <init>(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/M;)V */
    public static void initialize$2(Object self, Object bus, Object ipcLocker, Object migrationRequisite, Object timeline, Object hansel, Object cleanSlateExecutor, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = threading;
        o1 = "bus";
        o3 = bus;
        api.kotlin.jvm.internal.Intrinsics.f(bus, o1);
        o1 = "ipcLocker";
        o4 = ipcLocker;
        api.kotlin.jvm.internal.Intrinsics.f(ipcLocker, o1);
        o1 = "migrationRequisite";
        o5 = migrationRequisite;
        api.kotlin.jvm.internal.Intrinsics.f(migrationRequisite, o1);
        o1 = "timeline";
        o6 = timeline;
        api.kotlin.jvm.internal.Intrinsics.f(timeline, o1);
        o1 = "hansel";
        o7 = hansel;
        api.kotlin.jvm.internal.Intrinsics.f(hansel, o1);
        o1 = "cleanSlateExecutor";
        o8 = cleanSlateExecutor;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o1);
        o1 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = "migration-manager";
        o9 = ((api.p2.Threading) o0).b(o1);
        o2 = self;
        ((api.q3.MigrationManagerImpl) o2).$init$2(o3, o4, o5, o6, o7, o8, o9);
        return;
    }

    /** c(Lq3/i;)Lp3/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.q3.MigrationManagerImpl) arg1).ipcLocker;
        return arg1;
    }

    /** d()LF2/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.q3.MigrationManagerImpl.j;
        return o0;
    }

    /** e(Lq3/i;)Lq3/j; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.q3.MigrationManagerImpl) arg1).migrationRequisite;
        return arg1;
    }

    /** f(Lq3/i;)Lq3/k; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.q3.MigrationManagerImpl) arg1).reportedState;
        return arg1;
    }

    /** g(Lq3/i;)Lq3/m; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.q3.MigrationManagerImpl) arg1).timeline;
        return arg1;
    }

    /** h(Lq3/i;)Lq3/k$a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.q3.MigrationManagerImpl) arg1).m();
        return arg1;
    }

    /** i(Lq3/i;Lq3/k;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.q3.MigrationManagerImpl) arg1).r(arg2);
        return;
    }

    /** a()Lq3/k$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q3.MigrationManagerImpl) self).serial;
        o1 = api.q3.MigrationManagerImpl$e.$allocate();
        ((api.q3.MigrationManagerImpl$e) o1).$init(self);
        o0 = api.p2.ReportedFailures$E.a(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.q3.MigrationState$a.class);
        return o0;
    }

    /** b()Lq3/k; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.MigrationManagerImpl) self).reportedState;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.q3.MigrationManagerImpl) self).n();
                    i1 = (o0 instanceof api.q3.MigrationManagerImpl$b$b ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.q3.MigrationManagerImpl$b$b.class);
                    o0 = ((api.q3.MigrationManagerImpl$b$b) o0).a();
                    block = 6; continue;
                case 3:
                    i0 = (o0 instanceof api.q3.MigrationManagerImpl$b$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.q3.MigrationState$a$e.b;
                    block = 6; continue;
                case 5:
                    o0 = api.q3.MigrationState$c.b;
                case 6:
                    return o0;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q3.MigrationManagerImpl.j;
        o1 = "Request \'activate the Clean Slate protocol\' received";
        ((api.F2.Logger) o0).info(o1);
        o1 = ((api.q3.MigrationManagerImpl) self).cleanSlateExecutor;
        ((api.q3.CleanSlateExecutor) o1).a();
        o1 = "The Clean Slate protocol has been completed";
        ((api.F2.Logger) o0).info(o1);
        return;
    }

    /** k(Ljava/util/List;)Ljava/util/List; */
    public static Object k(Object self, Object path) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q3.MigrationManagerImpl.j;
                    i1 = ((api.java.util.List) path).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The difference in Timeline between the point here we are and the point we should be is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ".";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    o1 = "Let\'s apply adaptations for all Timeline points";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) path).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = i2 + 1;
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.m6.Tuples$n.class);
                    o5 = ((api.m6.Tuples$n) o3).a();
                    o5 = bridge.Runtime.cast(o5, api.q3.TimelinePoint.class);
                    o3 = ((api.m6.Tuples$n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.q3.Adaptation.class);
                    o6 = api.q3.MigrationState$b$a.$allocate();
                    i7 = ((api.java.util.List) path).size();
                    ((api.q3.MigrationState$b$a) o6).$init(o5, i2, i7);
                    ((api.q3.MigrationManagerImpl) self).r(o6);
                    ((api.q3.MigrationManagerImpl) self).q(o5);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.q3.Adaptation) o3).b();
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    ((api.java.util.ArrayList) o0).add(o2);
                    i3 = (o2 instanceof api.q3.AdaptationResult$a ? 1 : 0);
                    o6 = "#";
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i2 = ((api.q3.TimelinePoint) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "Adaptation applied successfully";
                    o6 = "All Okay";
                    ((api.q3.MigrationManagerImpl) self).o(o5, o6, o2, o3);
                    block = 15; continue;
                case 9:
                    i3 = (o2 instanceof api.q3.AdaptationResult$c ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i2 = ((api.q3.TimelinePoint) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "Something was wrong, but we can continue";
                    o6 = "Applied with some problems";
                    ((api.q3.MigrationManagerImpl) self).o(o5, o6, o2, o3);
                    block = 15; continue;
                case 11:
                    i3 = (o2 instanceof api.q3.AdaptationResult$b ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    path = "unknown";
                    o1 = "\'Clean State\' protocol should be activated";
                    o2 = "Has not been applied";
                    ((api.q3.MigrationManagerImpl) self).o(o5, o2, path, o1);
                    ((api.q3.MigrationManagerImpl) self).j();
                    return o0;
                case 13:
                    if (o2 != null) { block = 15; continue; }
                case 14:
                    i2 = ((api.q3.TimelinePoint) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "No adaptation, but we can continue";
                    o6 = "No adaptation specified for this point";
                    ((api.q3.MigrationManagerImpl) self).o(o5, o6, o2, o3);
                case 15:
                    i2 = i4;
                    block = 1; continue;
                case 16:
                    path = api.q3.MigrationManagerImpl.j;
                    o1 = "Adaptations have been finished, Timeline is normalized";
                    ((api.F2.Logger) path).info(o1);
                    return o0;
            }
        }
    }

    /** l(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object l(Object self, Object title, int pointId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.kotlin.jvm.internal.Ref$F.$allocate();
        ((api.kotlin.jvm.internal.Ref$F) o0).$init();
        o1 = "";
        ((api.kotlin.jvm.internal.Ref$F) o0).e = o1;
        o1 = "Name";
        o2 = "Value";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
        o1 = api.n6.q.p(o1);
        o2 = api.q3.MigrationManagerImpl$c.$allocate();
        ((api.q3.MigrationManagerImpl$c) o2).$init(o0);
        o3 = api.q3.MigrationManagerImpl$d.$allocate();
        ((api.q3.MigrationManagerImpl$d) o3).$init(title, pointId, self);
        api.X2.TablePrinterPackager$f.a(o1, o2, o3);
        title = ((api.kotlin.jvm.internal.Ref$F) o0).e;
        title = bridge.Runtime.cast(title, api.java.lang.String.class);
        return title;
    }

    /** m()Lq3/k$a; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.MigrationManagerImpl) self).n();
                    i1 = (o0 instanceof api.q3.MigrationManagerImpl$b$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.q3.MigrationManagerImpl.j;
                    o0 = bridge.Runtime.cast(o0, api.q3.MigrationManagerImpl$b$b.class);
                    o2 = ((api.q3.MigrationManagerImpl$b$b) o0).a();
                    o2 = ((api.q3.MigrationState) o2).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "No migration to run: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).info(o2);
                    o0 = ((api.q3.MigrationManagerImpl$b$b) o0).a();
                    block = 15; continue;
                case 2:
                    i1 = (o0 instanceof api.q3.MigrationManagerImpl$b$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.q3.MigrationManagerImpl.j;
                    o2 = "The point on Timeline not found, maybe application has been started just now, migration is not required";
                    ((api.F2.Logger) o1).info(o2);
                    o0 = bridge.Runtime.cast(o0, api.q3.MigrationManagerImpl$b$a.class);
                    o0 = ((api.q3.MigrationManagerImpl$b$a) o0).a();
                    ((api.q3.MigrationManagerImpl) self).s(o0);
                    o0 = api.q3.MigrationState$a$e.b;
                    block = 15; continue;
                case 4:
                    i1 = (o0 instanceof api.q3.MigrationManagerImpl$b$d ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.q3.MigrationManagerImpl.j;
                    o0 = bridge.Runtime.cast(o0, api.q3.MigrationManagerImpl$b$d.class);
                    i2 = ((api.q3.MigrationManagerImpl$b$d) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "\n                The point #";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " the data claims to be at is not on this Timeline.\n\n                The migration of the app from unregistered point is too dangerous for entire application, the \'Clean Slate\' protocol should be activated.\n                ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o2 = api.V7.o.g(o2);
                    ((api.F2.Logger) o1).info(o2);
                    ((api.q3.MigrationManagerImpl) self).j();
                    o0 = ((api.q3.MigrationManagerImpl$b$d) o0).b();
                    ((api.q3.MigrationManagerImpl) self).s(o0);
                    o0 = api.q3.MigrationState$a$e.b;
                    block = 15; continue;
                case 6:
                    i1 = (o0 instanceof api.q3.MigrationManagerImpl$b$c ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.q3.MigrationManagerImpl$b$c.class);
                    i1 = ((api.q3.MigrationManagerImpl$b$c) o0).a();
                    o2 = ((api.q3.MigrationManagerImpl$b$c) o0).c();
                    ((api.q3.MigrationManagerImpl) self).p(i1, o2);
                    o1 = ((api.q3.MigrationManagerImpl$b$c) o0).b();
                    o1 = ((api.q3.MigrationManagerImpl) self).k(o1);
                    o2 = ((api.q3.MigrationManagerImpl$b$c) o0).c();
                    ((api.q3.MigrationManagerImpl) self).s(o2);
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.q3.AdaptationResult.class);
                    i2 = (o2 instanceof api.q3.AdaptationResult$b ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 13:
                    o0 = api.q3.MigrationState$a$a.b;
                    block = 15; continue;
                case 14:
                    o1 = api.q3.MigrationState$a$c.$allocate();
                    o0 = ((api.q3.MigrationManagerImpl$b$c) o0).c();
                    ((api.q3.MigrationState$a$c) o1).$init(o0);
                    o0 = o1;
                case 15:
                    return o0;
                case 16:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** n()Lq3/i$b; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.MigrationManagerImpl) self).timeline;
                    o0 = ((api.q3.Timeline) o0).getNewestPoint();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.q3.MigrationManagerImpl$b$b.$allocate();
                    o1 = api.q3.MigrationState$a$b.b;
                    ((api.q3.MigrationManagerImpl$b$b) o0).$init(o1);
                    return o0;
                case 2:
                    o1 = ((api.q3.MigrationManagerImpl) self).hansel;
                    o1 = ((api.q3.Hansel) o1).a();
                    if (o1 == null) { block = 8; continue; }
                case 3:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o2 = ((api.q3.MigrationManagerImpl) self).timeline;
                    o2 = ((api.q3.Timeline) o2).b(i1);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.q3.MigrationManagerImpl$b$d.$allocate();
                    ((api.q3.MigrationManagerImpl$b$d) o2).$init(o0, i1);
                    return o2;
                case 5:
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.q3.MigrationManagerImpl$b$b.$allocate();
                    o1 = api.q3.MigrationState$a$d.b;
                    ((api.q3.MigrationManagerImpl$b$b) o0).$init(o1);
                    return o0;
                case 7:
                    o3 = api.q3.MigrationManagerImpl$b$c.$allocate();
                    ((api.q3.MigrationManagerImpl$b$c) o3).$init(o2, o0, i1);
                    return o3;
                case 8:
                    o1 = api.q3.MigrationManagerImpl$b$a.$allocate();
                    ((api.q3.MigrationManagerImpl$b$a) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** o(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void o(Object self, Object point, Object status, Object timelinePoint, Object comment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = ((api.q3.TimelinePoint) point).b();
        point = ((api.q3.TimelinePoint) point).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "#";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = " ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(point);
        point = ((api.java.lang.StringBuilder) o1).$toString();
        o0 = "Point";
        point = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) point};
        point = api.n6.q.p(point);
        o0 = api.q3.MigrationManagerImpl$f.$allocate();
        o1 = api.q3.MigrationManagerImpl.j;
        ((api.q3.MigrationManagerImpl$f) o0).$init(o1);
        o1 = api.q3.MigrationManagerImpl$g.$allocate();
        ((api.q3.MigrationManagerImpl$g) o1).$init(status, timelinePoint, comment);
        api.X2.TablePrinterPackager$f.a(point, o0, o1);
        return;
    }

    /** p(ILq3/n;)V */
    public static void p(Object self, int crumbId, Object newestTimelinePoint) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i2 = 0, iA2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Migration is needed.";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "append(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        i2 = 10;
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o3 = "The Timeline point here we are";
        oA1 = ((api.q3.MigrationManagerImpl) self).l(o3, crumbId);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        oA1 = "The newest Timeline point we should be";
        iA2 = ((api.q3.TimelinePoint) newestTimelinePoint).b();
        oA1 = ((api.q3.MigrationManagerImpl) self).l(oA1, iA2);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        oA1 = api.q3.MigrationManagerImpl.j;
        newestTimelinePoint = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(newestTimelinePoint, o0);
        ((api.F2.Logger) oA1).info(newestTimelinePoint);
        return;
    }

    /** q(Lq3/n;)V */
    public static void q(Object self, Object point) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "Name";
        o1 = "Value";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.n6.q.p(o0);
        o1 = api.q3.MigrationManagerImpl$h.$allocate();
        o2 = api.q3.MigrationManagerImpl.j;
        ((api.q3.MigrationManagerImpl$h) o1).$init(o2);
        o2 = api.q3.MigrationManagerImpl$i.$allocate();
        ((api.q3.MigrationManagerImpl$i) o2).$init(point);
        api.X2.TablePrinterPackager$f.a(o0, o1, o2);
        return;
    }

    /** r(Lq3/k;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        ((api.q3.MigrationManagerImpl) self).reportedState = arg1;
        o0 = api.q3.MigrationManagerImpl.j;
        o1 = ((api.q3.MigrationState) arg1).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Migration state: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.q3.MigrationManagerImpl) self).bus;
        o1 = api.q3.MigrationState.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.p2.Bus) o0).b(o1, arg1);
        return;
    }

    /** s(Lq3/n;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.q3.MigrationManagerImpl.j;
        i1 = ((api.q3.TimelinePoint) arg1).b();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "The data has reached the point #";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i1);
        o1 = ", let\'s save it as a bread crumb";
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.q3.MigrationManagerImpl) self).hansel;
        iA1 = ((api.q3.TimelinePoint) arg1).b();
        ((api.q3.Hansel) o0).b(iA1);
        return;
    }
}
