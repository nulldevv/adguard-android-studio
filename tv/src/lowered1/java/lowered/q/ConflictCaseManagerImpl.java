package lowered.q;

/** ConflictCaseManagerImpl.kt (q.c) */
public final class ConflictCaseManagerImpl {
    /** Lq/c$d; */
    public static Object q;
    /** LF2/n; */
    public static Object r;
    /** Landroid/content/Context; */
    public Object context;
    /** LB0/c; */
    public Object notificationManager;
    /** Lh/d; */
    public Object appsProvider;
    /** Lt1/c; */
    public Object storage;
    /** Ls1/h; */
    public Object links;
    /** LS0/a; */
    public Object protectionSettingsManager;
    /** LB4/f; */
    public Object localization;
    /** Ljava/util/Map; */
    public Object preDefinedCasesForUnsupportedBrowsers;
    /** Ljava/util/List; */
    public Object samsungPayLanguagesCodes;
    /** Lq/c$c; */
    public Object assistant;
    /** Ljava/util/Map; */
    public Object preDefinedCasesForConflictApplications;
    /** Ljava/util/HashMap; */
    public Object notificationKeysWithInfo;
    /** Lp2/K; */
    public Object notificationsExecutor;
    /** Lq/e; */
    public Object state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q.ConflictCaseManagerImpl$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q.ConflictCaseManagerImpl$d) o0).$init(o1);
        api.q.ConflictCaseManagerImpl.q = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.q.ConflictCaseManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.q.ConflictCaseManagerImpl.r = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LB0/c;Lh/d;Lt1/c;Ls1/h;LS0/a;LB4/f;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object notificationManager, Object appsProvider, Object storage, Object links, Object protectionSettingsManager, Object localization, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = self;
        o1 = context;
        o2 = notificationManager;
        o3 = appsProvider;
        o4 = storage;
        o5 = links;
        o6 = protectionSettingsManager;
        o7 = localization;
        o8 = threading;
        o9 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o9 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o9);
        o9 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o9);
        o9 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o9);
        o9 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o9);
        o9 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o9);
        o9 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o9);
        o9 = "bus";
        o10 = bus;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        o9 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(o8, o9);
        ((api.java.lang.Object) self).$init();
        ((api.q.ConflictCaseManagerImpl) o0).context = o1;
        ((api.q.ConflictCaseManagerImpl) o0).notificationManager = o2;
        ((api.q.ConflictCaseManagerImpl) o0).appsProvider = o3;
        ((api.q.ConflictCaseManagerImpl) o0).storage = o4;
        ((api.q.ConflictCaseManagerImpl) o0).links = o5;
        ((api.q.ConflictCaseManagerImpl) o0).protectionSettingsManager = o6;
        ((api.q.ConflictCaseManagerImpl) o0).localization = o7;
        o1 = api.q.SuspiciousApp$c.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        i4 = 0;
        o4 = null;
        i5 = 2;
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o11 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$d.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o12 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$n.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o13 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$o.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o14 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$l.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o15 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$m.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o16 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$g.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o17 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$f.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o18 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$a.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        o4 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
        ((api.q.ConflictCases$c) o3).$init(o1, o4);
        o19 = api.m6.Tuples$t.a(o2, o3);
        o1 = api.q.SuspiciousApp$b.b;
        o2 = ((api.q.SuspiciousApp) o1).a();
        o3 = api.q.ConflictCases$c.$allocate();
        ((api.q.ConflictCases$c) o3).$init(o1, o4);
        o20 = api.m6.Tuples$t.a(o2, o3);
        o1 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o11, (api.m6.Tuples$n) o12, (api.m6.Tuples$n) o13, (api.m6.Tuples$n) o14, (api.m6.Tuples$n) o15, (api.m6.Tuples$n) o16, (api.m6.Tuples$n) o17, (api.m6.Tuples$n) o18, (api.m6.Tuples$n) o19, (api.m6.Tuples$n) o20};
        o1 = api.n6.L.k(o1);
        ((api.q.ConflictCaseManagerImpl) o0).preDefinedCasesForUnsupportedBrowsers = o1;
        o1 = "ko";
        o2 = "ko-KR";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
        o1 = api.n6.q.p(o1);
        ((api.q.ConflictCaseManagerImpl) o0).samsungPayLanguagesCodes = o1;
        o2 = api.q.ConflictCaseManagerImpl$c.$allocate();
        ((api.q.ConflictCaseManagerImpl$c) o2).$init();
        ((api.q.ConflictCaseManagerImpl) o0).assistant = o2;
        o2 = api.q.SuspiciousApp$k.b;
        o3 = ((api.q.SuspiciousApp) o2).a();
        o4 = api.q.ConflictCases$a.$allocate();
        o5 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
        ((api.q.ConflictCases$a) o4).$init(o2, o5);
        o2 = api.m6.Tuples$t.a(o3, o4);
        o3 = api.q.SuspiciousApp$e.b;
        o4 = ((api.q.SuspiciousApp) o3).a();
        o6 = api.q.ConflictCases$a.$allocate();
        ((api.q.ConflictCases$a) o6).$init(o3, o5);
        o3 = api.m6.Tuples$t.a(o4, o6);
        o4 = api.q.SuspiciousApp$h.b;
        o6 = ((api.q.SuspiciousApp) o4).a();
        o7 = api.q.ConflictCases$b.$allocate();
        ((api.q.ConflictCases$b) o7).$init(o4, o5, o1);
        o4 = api.m6.Tuples$t.a(o6, o7);
        o6 = api.q.SuspiciousApp$j.b;
        o7 = ((api.q.SuspiciousApp) o6).a();
        o9 = api.q.ConflictCases$b.$allocate();
        ((api.q.ConflictCases$b) o9).$init(o6, o5, o1);
        o6 = api.m6.Tuples$t.a(o7, o9);
        o7 = api.q.SuspiciousApp$i.b;
        o9 = ((api.q.SuspiciousApp) o7).a();
        o11 = api.q.ConflictCases$b.$allocate();
        ((api.q.ConflictCases$b) o11).$init(o7, o5, o1);
        o1 = api.m6.Tuples$t.a(o9, o11);
        o1 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o2, (api.m6.Tuples$n) o3, (api.m6.Tuples$n) o4, (api.m6.Tuples$n) o6, (api.m6.Tuples$n) o1};
        o1 = api.n6.L.k(o1);
        ((api.q.ConflictCaseManagerImpl) o0).preDefinedCasesForConflictApplications = o1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.q.ConflictCaseManagerImpl) o0).notificationKeysWithInfo = o1;
        o1 = "conflict-notifications";
        o1 = ((api.p2.Threading) o8).b(o1);
        ((api.q.ConflictCaseManagerImpl) o0).notificationsExecutor = o1;
        o1 = api.q.State.Standby;
        ((api.q.ConflictCaseManagerImpl) o0).state = o1;
        o1 = api.q.ConflictCaseManagerImpl$a.$allocate();
        ((api.q.ConflictCaseManagerImpl$a) o1).$init(o0);
        o2 = api.E.FilteringLogUpdatedEvent.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        context = bus;
        notificationManager = o2;
        iA3 = i3;
        iA4 = i4;
        iA5 = i5;
        protectionSettingsManager = o1;
        ((api.p2.Bus) context).c(notificationManager, iA3, iA4, iA5, protectionSettingsManager);
        o1 = api.q.ConflictCaseManagerImpl$b.$allocate();
        ((api.q.ConflictCaseManagerImpl$b) o1).$init(o0);
        o2 = api.N0.StateInfo.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        notificationManager = o2;
        protectionSettingsManager = o1;
        ((api.p2.Bus) context).c(notificationManager, iA3, iA4, iA5, protectionSettingsManager);
        o1 = api.q.ConflictCaseManagerImpl.r;
        o2 = "Conflict Case manager is initialized";
        ((api.F2.Logger) o1).info(o2);
        return;
    }

    /** O0()LF2/n; */
    public static Object O0() throws Throwable {
        Object o0 = null;
        o0 = api.q.ConflictCaseManagerImpl.r;
        return o0;
    }

    /** R1(Lq/c;)Ljava/util/HashMap; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).notificationKeysWithInfo;
        return arg1;
    }

    /** S1(Lq/c;)LB0/c; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).notificationManager;
        return arg1;
    }

    /** T1(Lq/c;)LS0/a; */
    public static Object T1(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).protectionSettingsManager;
        return arg1;
    }

    /** U1(Lq/c;Lq/d;)Ljava/lang/String; */
    public static Object U1(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).k2(arg2);
        return arg1;
    }

    /** V1(Lq/c;)Ljava/util/Set; */
    public static Object V1(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).getShownNotificationUniqueIds();
        return arg1;
    }

    /** W1(Lq/c;)Lq/e; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).state;
        return arg1;
    }

    /** X1(Lq/c;)Lt1/c; */
    public static Object X1(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).storage;
        return arg1;
    }

    /** Y1(Lq/c;Lq/d;Ljava/util/List;)Ljava/lang/String; */
    public static Object Y1(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).m2(arg2, arg3);
        return arg1;
    }

    /** Z1(Lq/c;Lq/d;)Ljava/lang/String; */
    public static Object Z1(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).n2(arg2);
        return arg1;
    }

    /** a2(Lq/c;Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a; */
    public static Object a2(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).o2(arg2, arg3);
        return arg1;
    }

    /** b2(Lq/c;)[Lq/a; */
    public static Object b2(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).p2();
        return arg1;
    }

    /** c2(Lq/c;[Lq/a;)V */
    public static void c2(Object arg1, Object arg2) throws Throwable {
        ((api.q.ConflictCaseManagerImpl) arg1).q2(arg2);
        return;
    }

    /** d2(Lq/c;LE/m;)V */
    public static void d2(Object arg1, Object arg2) throws Throwable {
        ((api.q.ConflictCaseManagerImpl) arg1).r2(arg2);
        return;
    }

    /** e2(Lq/c;LN0/i;)V */
    public static void e2(Object arg1, Object arg2) throws Throwable {
        ((api.q.ConflictCaseManagerImpl) arg1).s2(arg2);
        return;
    }

    /** f2(Lq/c;Lq/e;)V */
    public static void f2(Object arg1, Object arg2) throws Throwable {
        ((api.q.ConflictCaseManagerImpl) arg1).state = arg2;
        return;
    }

    /** z0(Lq/c;)Lh/d; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.q.ConflictCaseManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q.ConflictCaseManagerImpl) self).i2();
        return o0;
    }

    /** g2(Lq/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2; */
    public static Object g2(Object self, Object notificationKey, Object packageNames) throws Throwable {
        Object o0 = null;
        o0 = api.q.ConflictCaseManagerImpl$g.$allocate();
        ((api.q.ConflictCaseManagerImpl$g) o0).$init(self, notificationKey, packageNames);
        return o0;
    }

    /** h2(Ljava/util/List;Ljava/util/Set;)Z */
    public static int h2(Object self, Object excludeCodes, Object locales) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "excludeCodes";
                    api.kotlin.jvm.internal.Intrinsics.f(excludeCodes, o0);
                    o0 = "locales";
                    api.kotlin.jvm.internal.Intrinsics.f(locales, o0);
                    i0 = (excludeCodes instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) excludeCodes).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    excludeCodes = ((api.java.lang.Iterable) excludeCodes).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) excludeCodes).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) excludeCodes).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i2 = (locales instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    i2 = ((api.java.util.Collection) locales).isEmpty();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    o2 = ((api.java.lang.Iterable) locales).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = 1;
                    i3 = api.V7.o.x(o3, o0, i4);
                    if (i3 == 0) { block = 9; continue; }
                case 11:
                    i1 = i4;
                case 12:
                    return i1;
            }
        }
    }

    /** i2()LO/b; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O.ConflictCaseSettingsImpExData.$allocate();
        o1 = ((api.q.ConflictCaseManagerImpl) self).storage;
        o1 = ((api.t1.ConflictCaseSettingsStorage) o1).a();
        ((api.O.ConflictCaseSettingsImpExData) o0).$init(o1);
        return o0;
    }

    /** j2(Landroid/content/Context;)Ljava/util/Set; */
    public static Object j2(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = ((api.q.ConflictCaseManagerImpl) self).localization;
                    o1 = api.q.ConflictCaseManagerImpl.r;
                    o0 = api.B4.LocalizationExtensions.a(o0, context, o1);
                    o0 = api.n6.q.X0(o0);
                    o1 = ((api.q.ConflictCaseManagerImpl) self).localization;
                    o1 = ((api.B4.Localization) o1).a();
                    o1 = ((api.B4.LocaleInfo) o1).a();
                    ((api.java.util.HashSet) o0).add(o1);
                    context = ((api.android.content.Context) context).getResources();
                    context = ((api.android.content.res.Resources) context).getConfiguration();
                    context = ((api.android.content.res.Configuration) context).getLocales();
                    i1 = ((api.android.os.LocaleList) context).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    context = null;
                case 3:
                    if (context == null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    context = ((api.android.os.LocaleList) context).get(i1);
                    context = ((api.java.util.Locale) context).getLanguage();
                    ((api.java.util.HashSet) o0).add(context);
                case 5:
                    return o0;
            }
        }
    }

    /** k2(Lq/d;)Ljava/lang/String; */
    public static Object k2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q.ConflictCaseManagerImpl$f.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).links;
                    arg1 = ((api.s1.Links) arg1).j();
                    block = 7; continue;
                case 4:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).links;
                    arg1 = ((api.s1.Links) arg1).u();
                    block = 7; continue;
                case 6:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).links;
                    arg1 = ((api.s1.Links) arg1).y();
                case 7:
                    return arg1;
            }
        }
    }

    /** l2()Ljava/util/Set; */
    public static Object getShownNotificationUniqueIds(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q.ConflictCaseManagerImpl) self).storage;
                    o0 = ((api.t1.ConflictCaseSettingsStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q.ConflictCaseManagerImpl) self).assistant;
                    o0 = ((api.q.ConflictCaseManagerImpl$c) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** m1([Ljava/lang/String;)V */
    public static void m1(Object self, Object packageNames) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.f(packageNames, o0);
        o0 = ((api.q.ConflictCaseManagerImpl) self).notificationsExecutor;
        o1 = api.q.ConflictCaseManagerImpl$j.$allocate();
        ((api.q.ConflictCaseManagerImpl$j) o1).$init(packageNames, self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** m2(Lq/d;Ljava/util/List;)Ljava/lang/String; */
    public static Object m2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q.ConflictCaseManagerImpl$f.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.j.L;
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ", ";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = arg2;
                    arg2 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg1 = ((api.android.content.Context) arg1).getString(i0, arg2);
                    block = 7; continue;
                case 4:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).context;
                    iA2 = api.e.j.I;
                    arg1 = ((api.android.content.Context) arg1).getString(iA2);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.j.H;
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ", ";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = arg2;
                    arg2 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg1 = ((api.android.content.Context) arg1).getString(i0, arg2);
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    return arg1;
            }
        }
    }

    /** n2(Lq/d;)Ljava/lang/String; */
    public static Object n2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q.ConflictCaseManagerImpl$f.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.j.M;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 4:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.j.J;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.q.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.j.K;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    return arg1;
            }
        }
    }

    /** o2(Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a; */
    public static Object o2(Object self, Object browser, Object routingMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q.ConflictCaseManagerImpl) self).getShownNotificationUniqueIds();
                    i0 = ((api.java.util.Set) o0).contains(browser);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    routingMode = api.q.ConflictCaseManagerImpl.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "App conflict notification for ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(browser);
                    browser = " was shown earlier";
                    ((api.java.lang.StringBuilder) o0).append(browser);
                    browser = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) routingMode).debug(browser);
                    block = 6; continue;
                case 2:
                    o0 = ((api.q.ConflictCaseManagerImpl) self).preDefinedCasesForUnsupportedBrowsers;
                    browser = ((api.java.util.Map) o0).get(browser);
                    browser = bridge.Runtime.cast(browser, api.q.ConflictCases$c.class);
                    if (browser == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.q.ConflictCases$c) browser).getRoutingMode();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.q.ConflictCases$c) browser).getRoutingMode();
                    if (o0 != routingMode) { block = 6; continue; }
                case 5:
                    o1 = browser;
                case 6:
                    return o1;
            }
        }
    }

    /** p2()[Lq/a; */
    public static Object p2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q.ConflictCaseManagerImpl) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    o4 = ((api.q.ConflictCaseManagerImpl) self).getShownNotificationUniqueIds();
                    o5 = ((api.h.AppsProvider$d) o3).b();
                    i4 = ((api.java.util.Set) o4).contains(o5);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = api.q.ConflictCaseManagerImpl.r;
                    o3 = ((api.h.AppsProvider$d) o3).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "App conflict notification for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o3 = " was shown earlier";
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o4).debug(o3);
                    block = 13; continue;
                case 4:
                    o4 = ((api.q.ConflictCaseManagerImpl) self).preDefinedCasesForConflictApplications;
                    o3 = ((api.h.AppsProvider$d) o3).b();
                    o3 = ((api.java.util.Map) o4).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.q.ConflictCases.class);
                    i4 = (o3 instanceof api.q.ConflictCases$a ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 5:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.q.ConflictCases$a.class);
                    o6 = ((api.q.ConflictCases$a) o4).getRoutingMode();
                    if (o6 == null) { block = 12; continue; }
                case 6:
                    o4 = ((api.q.ConflictCases$a) o4).getRoutingMode();
                    o6 = ((api.q.ConflictCaseManagerImpl) self).protectionSettingsManager;
                    o6 = ((api.S0.ProtectionSettingsManager) o6).q0();
                    if (o4 != o6) { block = 13; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    i4 = (o3 instanceof api.q.ConflictCases$b ? 1 : 0);
                    if (i4 == 0) { block = 13; continue; }
                case 9:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.q.ConflictCases$b.class);
                    o6 = ((api.q.ConflictCases$b) o4).getRoutingMode();
                    if (o6 == null) { block = 11; continue; }
                case 10:
                    o6 = ((api.q.ConflictCases$b) o4).getRoutingMode();
                    o7 = ((api.q.ConflictCaseManagerImpl) self).protectionSettingsManager;
                    o7 = ((api.S0.ProtectionSettingsManager) o7).q0();
                    if (o6 != o7) { block = 13; continue; }
                case 11:
                    o4 = ((api.q.ConflictCases$b) o4).getLanguageCodes();
                    o6 = ((api.q.ConflictCaseManagerImpl) self).context;
                    o6 = ((api.q.ConflictCaseManagerImpl) self).j2(o6);
                    i4 = ((api.q.ConflictCaseManagerImpl) self).h2(o4, o6);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    o5 = o3;
                case 13:
                    if (o5 == null) { block = 1; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 1; continue;
                case 15:
                    o0 = new api.q.ConflictCases[i1];
                    o0 = ((api.java.util.Collection) o2).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.q.ConflictCases[].class);
                    return o0;
            }
        }
    }

    /** q2([Lq/a;)V */
    public static void q2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.n6.i.G(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.q.ConflictCases.class);
                    o1 = ((api.q.ConflictCases) o0).a();
                    o2 = ((api.q.ConflictCases) o0).b();
                    o0 = ((api.q.ConflictCaseManagerImpl) self).t2(o0);
                    ((api.q.ConflictCaseManagerImpl) self).u2(o1, o2, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** r2(LE/m;)V */
    public static void r2(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q.ConflictCaseManagerImpl) self).notificationsExecutor;
        o1 = api.q.ConflictCaseManagerImpl$h.$allocate();
        ((api.q.ConflictCaseManagerImpl$h) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** s2(LN0/i;)V */
    public static void s2(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q.ConflictCaseManagerImpl) self).notificationsExecutor;
        o1 = api.q.ConflictCaseManagerImpl$i.$allocate();
        ((api.q.ConflictCaseManagerImpl$i) o1).$init(stateInfo, self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** t2(Lq/a;)Ljava/lang/String; */
    public static Object t2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.q.ConflictCases$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.q.ConflictCases$c.class);
                    arg1 = ((api.q.ConflictCases$c) arg1).getSuspiciousApp();
                    arg1 = ((api.q.SuspiciousApp) arg1).a();
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.q.ConflictCases$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.q.ConflictCases$a.class);
                    arg1 = ((api.q.ConflictCases$a) arg1).getSuspiciousApp();
                    arg1 = ((api.q.SuspiciousApp) arg1).a();
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.q.ConflictCases$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.q.ConflictCases$b.class);
                    arg1 = ((api.q.ConflictCases$b) arg1).getSuspiciousApp();
                    arg1 = ((api.q.SuspiciousApp) arg1).a();
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** u2(Ljava/lang/String;Lq/d;Ljava/lang/String;)V */
    public static void u2(Object self, Object caseDescription, Object notificationKey, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q.ConflictCaseManagerImpl.r;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The conflict case \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(caseDescription);
                    caseDescription = "\' is occurred, let\'s show the notification";
                    ((api.java.lang.StringBuilder) o1).append(caseDescription);
                    caseDescription = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(caseDescription);
                    caseDescription = ((api.q.ConflictCaseManagerImpl) self).notificationKeysWithInfo;
                    caseDescription = ((api.java.util.HashMap) caseDescription).get(notificationKey);
                    caseDescription = bridge.Runtime.cast(caseDescription, api.q.ConflictCaseManagerImpl$e.class);
                    if (caseDescription == null) { block = 2; continue; }
                case 1:
                    caseDescription = ((api.q.ConflictCaseManagerImpl$e) caseDescription).getPackageNames();
                    if (caseDescription != null) { block = 3; continue; }
                case 2:
                    caseDescription = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) caseDescription).$init();
                case 3:
                    if (packageName == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.Set) caseDescription).add(packageName);
                case 5:
                    o3 = ((api.q.ConflictCaseManagerImpl) self).g2(notificationKey, caseDescription);
                    packageName = ((api.q.ConflictCaseManagerImpl) self).notificationKeysWithInfo;
                    packageName = ((api.java.util.HashMap) packageName).get(notificationKey);
                    packageName = bridge.Runtime.cast(packageName, api.q.ConflictCaseManagerImpl$e.class);
                    if (packageName != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.q.ConflictCaseManagerImpl) self).notificationManager;
                    o1 = api.B0.ChannelInfo.AppConflict;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    iA3 = 0;
                    packageName = null;
                    o2 = o3;
                    o3 = packageName;
                    packageName = api.P3.NotificationManager$a.b(o0, o1, o2, o3, i4, o5);
                    o0 = ((api.q.ConflictCaseManagerImpl) self).notificationKeysWithInfo;
                    o1 = api.q.ConflictCaseManagerImpl$e.$allocate();
                    ((api.q.ConflictCaseManagerImpl$e) o1).$init(packageName, caseDescription);
                    ((api.java.util.Map) o0).put(notificationKey, o1);
                    block = 8; continue;
                case 7:
                    o0 = ((api.q.ConflictCaseManagerImpl) self).notificationManager;
                    o1 = api.B0.ChannelInfo.AppConflict;
                    o2 = ((api.q.ConflictCaseManagerImpl$e) packageName).getNotificationId();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.P3.NotificationManager$a.c(o0, o1, o2, o3, o4, i5, o6);
                case 8:
                    return;
            }
        }
    }
}
