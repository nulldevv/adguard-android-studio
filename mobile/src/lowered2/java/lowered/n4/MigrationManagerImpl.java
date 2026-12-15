package lowered.n4;

/** MigrationManagerImpl.kt (n4.i) */
public final class MigrationManagerImpl {
    /** Ln4/i$a; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** Lm3/e; */
    public Object bus;
    /** Lm4/a; */
    public Object ipcLocker;
    /** Ln4/j; */
    public Object migrationRequisite;
    /** Ln4/m; */
    public Object timeline;
    /** Ln4/f; */
    public Object hansel;
    /** Ln4/e; */
    public Object cleanSlateExecutor;
    /** Lm3/L; */
    public Object serial;
    /** Ln4/k; */
    public volatile Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n4.MigrationManagerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n4.MigrationManagerImpl$a) o0).$init(o1);
        api.n4.MigrationManagerImpl.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.n4.MigrationManagerImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.n4.MigrationManagerImpl.j = o0;
        return;
    }

    /** <init>(Lm3/e;Lm4/a;Ln4/j;Ln4/m;Ln4/f;Ln4/e;Lm3/L;)V */
    public static void initialize(Object self, Object bus, Object ipcLocker, Object migrationRequisite, Object timeline, Object hansel, Object cleanSlateExecutor, Object serial) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.n4.MigrationManagerImpl) self).bus = bus;
        ((api.n4.MigrationManagerImpl) self).ipcLocker = ipcLocker;
        ((api.n4.MigrationManagerImpl) self).migrationRequisite = migrationRequisite;
        ((api.n4.MigrationManagerImpl) self).timeline = timeline;
        ((api.n4.MigrationManagerImpl) self).hansel = hansel;
        ((api.n4.MigrationManagerImpl) self).cleanSlateExecutor = cleanSlateExecutor;
        ((api.n4.MigrationManagerImpl) self).serial = serial;
        return;
    }

    /** <init>(Lm3/e;Lm4/a;Ln4/j;Ln4/m;Ln4/f;Ln4/e;Lm3/N;)V */
    public static void initialize$2(Object self, Object bus, Object ipcLocker, Object migrationRequisite, Object timeline, Object hansel, Object cleanSlateExecutor, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = threading;
        o1 = "bus";
        o3 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(bus, o1);
        o1 = "ipcLocker";
        o4 = ipcLocker;
        api.kotlin.jvm.internal.Intrinsics.g(ipcLocker, o1);
        o1 = "migrationRequisite";
        o5 = migrationRequisite;
        api.kotlin.jvm.internal.Intrinsics.g(migrationRequisite, o1);
        o1 = "timeline";
        o6 = timeline;
        api.kotlin.jvm.internal.Intrinsics.g(timeline, o1);
        o1 = "hansel";
        o7 = hansel;
        api.kotlin.jvm.internal.Intrinsics.g(hansel, o1);
        o1 = "cleanSlateExecutor";
        o8 = cleanSlateExecutor;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o1);
        o1 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
        o1 = "migration-manager";
        o9 = ((api.m3.Threading) o0).b(o1);
        o2 = self;
        ((api.n4.MigrationManagerImpl) o2).$init(o3, o4, o5, o6, o7, o8, o9);
        return;
    }

    /** c(Ln4/i;)Lm4/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.n4.MigrationManagerImpl) arg1).ipcLocker;
        return arg1;
    }

    /** d()LC3/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.n4.MigrationManagerImpl.j;
        return o0;
    }

    /** e(Ln4/i;)Ln4/j; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.n4.MigrationManagerImpl) arg1).migrationRequisite;
        return arg1;
    }

    /** f(Ln4/i;)Ln4/k; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.n4.MigrationManagerImpl) arg1).reportedState;
        return arg1;
    }

    /** g(Ln4/i;)Ln4/m; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.n4.MigrationManagerImpl) arg1).timeline;
        return arg1;
    }

    /** h(Ln4/i;)Ln4/k$a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.n4.MigrationManagerImpl) arg1).m();
        return arg1;
    }

    /** i(Ln4/i;Ln4/k;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.n4.MigrationManagerImpl) arg1).r(arg2);
        return;
    }

    /** a()Ln4/k$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n4.MigrationManagerImpl) self).serial;
        o1 = api.n4.MigrationManagerImpl$e.$allocate();
        ((api.n4.MigrationManagerImpl$e) o1).$init(self);
        o0 = api.m3.ReportedFailures$F.a(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.n4.MigrationState$a.class);
        return o0;
    }

    /** b()Ln4/k; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.MigrationManagerImpl) self).reportedState;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.n4.MigrationManagerImpl) self).n();
                    i1 = (o0 instanceof api.n4.MigrationManagerImpl$b$b ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.n4.MigrationManagerImpl$b$b.class);
                    o0 = ((api.n4.MigrationManagerImpl$b$b) o0).a();
                    block = 6; continue;
                case 3:
                    i0 = (o0 instanceof api.n4.MigrationManagerImpl$b$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.n4.MigrationState$a$e.b;
                    block = 6; continue;
                case 5:
                    o0 = api.n4.MigrationState$c.b;
                case 6:
                    return o0;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.n4.MigrationManagerImpl.j;
        o1 = "Request \'activate the Clean Slate protocol\' received";
        ((api.C3.Logger) o0).info(o1);
        o1 = ((api.n4.MigrationManagerImpl) self).cleanSlateExecutor;
        ((api.n4.CleanSlateExecutor) o1).a();
        o1 = "The Clean Slate protocol has been completed";
        ((api.C3.Logger) o0).info(o1);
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
                    o0 = api.n4.MigrationManagerImpl.j;
                    i1 = ((api.java.util.List) path).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The difference in Timeline between the point here we are and the point we should be is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ".";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    o1 = "Let\'s apply adaptations for all Timeline points";
                    ((api.C3.Logger) o0).info(o1);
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
                    api.f7.q.w();
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o3).a();
                    o5 = bridge.Runtime.cast(o5, api.n4.TimelinePoint.class);
                    o3 = ((api.e7.Tuples$n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.n4.Adaptation.class);
                    o6 = api.n4.MigrationState$b$a.$allocate();
                    i7 = ((api.java.util.List) path).size();
                    ((api.n4.MigrationState$b$a) o6).$init(o5, i2, i7);
                    ((api.n4.MigrationManagerImpl) self).r(o6);
                    ((api.n4.MigrationManagerImpl) self).q(o5);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.n4.Adaptation) o3).b();
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    ((api.java.util.ArrayList) o0).add(o2);
                    i3 = (o2 instanceof api.n4.AdaptationResult$a ? 1 : 0);
                    o6 = "#";
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i2 = ((api.n4.TimelinePoint) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "Adaptation applied successfully";
                    o6 = "All Okay";
                    ((api.n4.MigrationManagerImpl) self).o(o5, o6, o2, o3);
                    block = 15; continue;
                case 9:
                    i3 = (o2 instanceof api.n4.AdaptationResult$c ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i2 = ((api.n4.TimelinePoint) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "Something was wrong, but we can continue";
                    o6 = "Applied with some problems";
                    ((api.n4.MigrationManagerImpl) self).o(o5, o6, o2, o3);
                    block = 15; continue;
                case 11:
                    i3 = (o2 instanceof api.n4.AdaptationResult$b ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    path = "unknown";
                    o1 = "\'Clean State\' protocol should be activated";
                    o2 = "Has not been applied";
                    ((api.n4.MigrationManagerImpl) self).o(o5, o2, path, o1);
                    ((api.n4.MigrationManagerImpl) self).j();
                    return o0;
                case 13:
                    if (o2 != null) { block = 15; continue; }
                case 14:
                    i2 = ((api.n4.TimelinePoint) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "No adaptation, but we can continue";
                    o6 = "No adaptation specified for this point";
                    ((api.n4.MigrationManagerImpl) self).o(o5, o6, o2, o3);
                case 15:
                    i2 = i4;
                    block = 1; continue;
                case 16:
                    path = api.n4.MigrationManagerImpl.j;
                    o1 = "Adaptations have been finished, Timeline is normalized";
                    ((api.C3.Logger) path).info(o1);
                    return o0;
            }
        }
    }

    /** l(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object l(Object self, Object title, int pointId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o0).$init();
        o1 = "";
        ((api.kotlin.jvm.internal.Ref$G) o0).e = o1;
        o1 = "Name";
        o2 = "Value";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
        o1 = api.f7.q.p(o1);
        o2 = api.n4.MigrationManagerImpl$c.$allocate();
        ((api.n4.MigrationManagerImpl$c) o2).$init(o0);
        o3 = api.n4.MigrationManagerImpl$d.$allocate();
        ((api.n4.MigrationManagerImpl$d) o3).$init(title, pointId, self);
        api.U3.TablePrinterPackager$f.a(o1, o2, o3);
        title = ((api.kotlin.jvm.internal.Ref$G) o0).e;
        title = bridge.Runtime.cast(title, api.java.lang.String.class);
        return title;
    }

    /** m()Ln4/k$a; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.MigrationManagerImpl) self).n();
                    i1 = (o0 instanceof api.n4.MigrationManagerImpl$b$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.n4.MigrationManagerImpl.j;
                    o0 = bridge.Runtime.cast(o0, api.n4.MigrationManagerImpl$b$b.class);
                    o2 = ((api.n4.MigrationManagerImpl$b$b) o0).a();
                    o2 = ((api.n4.MigrationState) o2).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "No migration to run: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).info(o2);
                    o0 = ((api.n4.MigrationManagerImpl$b$b) o0).a();
                    block = 15; continue;
                case 2:
                    i1 = (o0 instanceof api.n4.MigrationManagerImpl$b$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.n4.MigrationManagerImpl.j;
                    o2 = "The point on Timeline not found, maybe application has been started just now, migration is not required";
                    ((api.C3.Logger) o1).info(o2);
                    o0 = bridge.Runtime.cast(o0, api.n4.MigrationManagerImpl$b$a.class);
                    o0 = ((api.n4.MigrationManagerImpl$b$a) o0).a();
                    ((api.n4.MigrationManagerImpl) self).s(o0);
                    o0 = api.n4.MigrationState$a$e.b;
                    block = 15; continue;
                case 4:
                    i1 = (o0 instanceof api.n4.MigrationManagerImpl$b$d ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.n4.MigrationManagerImpl.j;
                    o0 = bridge.Runtime.cast(o0, api.n4.MigrationManagerImpl$b$d.class);
                    i2 = ((api.n4.MigrationManagerImpl$b$d) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "\n                The point #";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " the data claims to be at is not on this Timeline.\n\n                The migration of the app from unregistered point is too dangerous for entire application, the \'Clean Slate\' protocol should be activated.\n                ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o2 = api.N8.o.g(o2);
                    ((api.C3.Logger) o1).info(o2);
                    ((api.n4.MigrationManagerImpl) self).j();
                    o0 = ((api.n4.MigrationManagerImpl$b$d) o0).b();
                    ((api.n4.MigrationManagerImpl) self).s(o0);
                    o0 = api.n4.MigrationState$a$e.b;
                    block = 15; continue;
                case 6:
                    i1 = (o0 instanceof api.n4.MigrationManagerImpl$b$c ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.n4.MigrationManagerImpl$b$c.class);
                    i1 = ((api.n4.MigrationManagerImpl$b$c) o0).a();
                    o2 = ((api.n4.MigrationManagerImpl$b$c) o0).c();
                    ((api.n4.MigrationManagerImpl) self).p(i1, o2);
                    o1 = ((api.n4.MigrationManagerImpl$b$c) o0).b();
                    o1 = ((api.n4.MigrationManagerImpl) self).k(o1);
                    o2 = ((api.n4.MigrationManagerImpl$b$c) o0).c();
                    ((api.n4.MigrationManagerImpl) self).s(o2);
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
                    o2 = bridge.Runtime.cast(o2, api.n4.AdaptationResult.class);
                    i2 = (o2 instanceof api.n4.AdaptationResult$b ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 13:
                    o0 = api.n4.MigrationState$a$a.b;
                    block = 15; continue;
                case 14:
                    o1 = api.n4.MigrationState$a$c.$allocate();
                    o0 = ((api.n4.MigrationManagerImpl$b$c) o0).c();
                    ((api.n4.MigrationState$a$c) o1).$init(o0);
                    o0 = o1;
                case 15:
                    return o0;
                case 16:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** n()Ln4/i$b; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.MigrationManagerImpl) self).timeline;
                    o0 = ((api.n4.Timeline) o0).getNewestPoint();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n4.MigrationManagerImpl$b$b.$allocate();
                    o1 = api.n4.MigrationState$a$b.b;
                    ((api.n4.MigrationManagerImpl$b$b) o0).$init(o1);
                    return o0;
                case 2:
                    o1 = ((api.n4.MigrationManagerImpl) self).hansel;
                    o1 = ((api.n4.Hansel) o1).a();
                    if (o1 == null) { block = 8; continue; }
                case 3:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o2 = ((api.n4.MigrationManagerImpl) self).timeline;
                    o2 = ((api.n4.Timeline) o2).b(i1);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.n4.MigrationManagerImpl$b$d.$allocate();
                    ((api.n4.MigrationManagerImpl$b$d) o2).$init(o0, i1);
                    return o2;
                case 5:
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.n4.MigrationManagerImpl$b$b.$allocate();
                    o1 = api.n4.MigrationState$a$d.b;
                    ((api.n4.MigrationManagerImpl$b$b) o0).$init(o1);
                    return o0;
                case 7:
                    o3 = api.n4.MigrationManagerImpl$b$c.$allocate();
                    ((api.n4.MigrationManagerImpl$b$c) o3).$init(o2, o0, i1);
                    return o3;
                case 8:
                    o1 = api.n4.MigrationManagerImpl$b$a.$allocate();
                    ((api.n4.MigrationManagerImpl$b$a) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** o(Ln4/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void o(Object self, Object point, Object status, Object timelinePoint, Object comment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = ((api.n4.TimelinePoint) point).b();
        point = ((api.n4.TimelinePoint) point).a();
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
        point = api.f7.q.p(point);
        o0 = api.n4.MigrationManagerImpl$f.$allocate();
        o1 = api.n4.MigrationManagerImpl.j;
        ((api.n4.MigrationManagerImpl$f) o0).$init(o1);
        o1 = api.n4.MigrationManagerImpl$g.$allocate();
        ((api.n4.MigrationManagerImpl$g) o1).$init(status, timelinePoint, comment);
        api.U3.TablePrinterPackager$f.a(point, o0, o1);
        return;
    }

    /** p(ILn4/n;)V */
    public static void p(Object self, int crumbId, Object newestTimelinePoint) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i2 = 0, iA2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Migration is needed.";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "append(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i2 = 10;
        ((api.java.lang.StringBuilder) o0).append$3(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o3 = "The Timeline point here we are";
        oA1 = ((api.n4.MigrationManagerImpl) self).l(o3, crumbId);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$3(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$3(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        oA1 = "The newest Timeline point we should be";
        iA2 = ((api.n4.TimelinePoint) newestTimelinePoint).b();
        oA1 = ((api.n4.MigrationManagerImpl) self).l(oA1, iA2);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$3(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        oA1 = api.n4.MigrationManagerImpl.j;
        newestTimelinePoint = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(newestTimelinePoint, o0);
        ((api.C3.Logger) oA1).info(newestTimelinePoint);
        return;
    }

    /** q(Ln4/n;)V */
    public static void q(Object self, Object point) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "Name";
        o1 = "Value";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.f7.q.p(o0);
        o1 = api.n4.MigrationManagerImpl$h.$allocate();
        o2 = api.n4.MigrationManagerImpl.j;
        ((api.n4.MigrationManagerImpl$h) o1).$init(o2);
        o2 = api.n4.MigrationManagerImpl$i.$allocate();
        ((api.n4.MigrationManagerImpl$i) o2).$init(point);
        api.U3.TablePrinterPackager$f.a(o0, o1, o2);
        return;
    }

    /** r(Ln4/k;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        ((api.n4.MigrationManagerImpl) self).reportedState = arg1;
        o0 = api.n4.MigrationManagerImpl.j;
        o1 = ((api.n4.MigrationState) arg1).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Migration state: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.n4.MigrationManagerImpl) self).bus;
        o1 = api.n4.MigrationState.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.m3.Bus$e) o0).a(o1, arg1);
        return;
    }

    /** s(Ln4/n;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.n4.MigrationManagerImpl.j;
        i1 = ((api.n4.TimelinePoint) arg1).b();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "The data has reached the point #";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i1);
        o1 = ", let\'s save it as a bread crumb";
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.n4.MigrationManagerImpl) self).hansel;
        iA1 = ((api.n4.TimelinePoint) arg1).b();
        ((api.n4.Hansel) o0).b(iA1);
        return;
    }
}
