package lowered.s;

/** ConflictCaseManagerImpl.kt (s.c) */
public final class ConflictCaseManagerImpl {
    /** Ls/c$d; */
    public static Object q;
    /** LC3/n; */
    public static Object r;
    /** Landroid/content/Context; */
    public Object context;
    /** LG0/c; */
    public Object notificationManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LE1/c; */
    public Object storage;
    /** LD1/h; */
    public Object links;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** LF5/f; */
    public Object localization;
    /** Ljava/util/Map; */
    public Object preDefinedCasesForUnsupportedBrowsers;
    /** Ljava/util/List; */
    public Object samsungPayLanguagesCodes;
    /** Ls/c$c; */
    public Object assistant;
    /** Ljava/util/Map; */
    public Object preDefinedCasesForConflictApplications;
    /** Ljava/util/HashMap; */
    public Object notificationKeysWithInfo;
    /** Lm3/L; */
    public Object notificationsExecutor;
    /** Ls/e; */
    public Object state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s.ConflictCaseManagerImpl$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s.ConflictCaseManagerImpl$d) o0).$init(o1);
        api.s.ConflictCaseManagerImpl.q = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.s.ConflictCaseManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.s.ConflictCaseManagerImpl.r = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LG0/c;Lh/d;LE1/c;LD1/h;LY0/c;LF5/f;Lm3/e;Lm3/N;)V */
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
        api.kotlin.jvm.internal.Intrinsics.g(o1, o9);
        o9 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o9);
        o9 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o9);
        o9 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o9);
        o9 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o9);
        o9 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o9);
        o9 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o9);
        o9 = "bus";
        o10 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(o10, o9);
        o9 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o9);
        ((api.java.lang.Object) self).$init();
        ((api.s.ConflictCaseManagerImpl) o0).context = o1;
        ((api.s.ConflictCaseManagerImpl) o0).notificationManager = o2;
        ((api.s.ConflictCaseManagerImpl) o0).appsProvider = o3;
        ((api.s.ConflictCaseManagerImpl) o0).storage = o4;
        ((api.s.ConflictCaseManagerImpl) o0).links = o5;
        ((api.s.ConflictCaseManagerImpl) o0).protectionSettingsManager = o6;
        ((api.s.ConflictCaseManagerImpl) o0).localization = o7;
        o1 = api.s.SuspiciousApp$c.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        i4 = 0;
        o4 = null;
        i5 = 2;
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o11 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$d.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o12 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$n.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o13 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$o.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o14 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$l.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o15 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$m.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o16 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$g.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o17 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$f.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4, i5, o4);
        o18 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$a.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        o4 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
        ((api.s.ConflictCases$c) o3).$init(o1, o4);
        o19 = api.e7.Tuples$t.a(o2, o3);
        o1 = api.s.SuspiciousApp$b.b;
        o2 = ((api.s.SuspiciousApp) o1).a();
        o3 = api.s.ConflictCases$c.$allocate();
        ((api.s.ConflictCases$c) o3).$init(o1, o4);
        o20 = api.e7.Tuples$t.a(o2, o3);
        o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o11, (api.e7.Tuples$n) o12, (api.e7.Tuples$n) o13, (api.e7.Tuples$n) o14, (api.e7.Tuples$n) o15, (api.e7.Tuples$n) o16, (api.e7.Tuples$n) o17, (api.e7.Tuples$n) o18, (api.e7.Tuples$n) o19, (api.e7.Tuples$n) o20};
        o1 = api.f7.L.k(o1);
        ((api.s.ConflictCaseManagerImpl) o0).preDefinedCasesForUnsupportedBrowsers = o1;
        o1 = "ko";
        o2 = "ko-KR";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
        o1 = api.f7.q.p(o1);
        ((api.s.ConflictCaseManagerImpl) o0).samsungPayLanguagesCodes = o1;
        o2 = api.s.ConflictCaseManagerImpl$c.$allocate();
        ((api.s.ConflictCaseManagerImpl$c) o2).$init();
        ((api.s.ConflictCaseManagerImpl) o0).assistant = o2;
        o2 = api.s.SuspiciousApp$k.b;
        o3 = ((api.s.SuspiciousApp) o2).a();
        o4 = api.s.ConflictCases$a.$allocate();
        o5 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
        ((api.s.ConflictCases$a) o4).$init(o2, o5);
        o2 = api.e7.Tuples$t.a(o3, o4);
        o3 = api.s.SuspiciousApp$e.b;
        o4 = ((api.s.SuspiciousApp) o3).a();
        o6 = api.s.ConflictCases$a.$allocate();
        ((api.s.ConflictCases$a) o6).$init(o3, o5);
        o3 = api.e7.Tuples$t.a(o4, o6);
        o4 = api.s.SuspiciousApp$h.b;
        o6 = ((api.s.SuspiciousApp) o4).a();
        o7 = api.s.ConflictCases$b.$allocate();
        ((api.s.ConflictCases$b) o7).$init(o4, o5, o1);
        o4 = api.e7.Tuples$t.a(o6, o7);
        o6 = api.s.SuspiciousApp$j.b;
        o7 = ((api.s.SuspiciousApp) o6).a();
        o9 = api.s.ConflictCases$b.$allocate();
        ((api.s.ConflictCases$b) o9).$init(o6, o5, o1);
        o6 = api.e7.Tuples$t.a(o7, o9);
        o7 = api.s.SuspiciousApp$i.b;
        o9 = ((api.s.SuspiciousApp) o7).a();
        o11 = api.s.ConflictCases$b.$allocate();
        ((api.s.ConflictCases$b) o11).$init(o7, o5, o1);
        o1 = api.e7.Tuples$t.a(o9, o11);
        o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o2, (api.e7.Tuples$n) o3, (api.e7.Tuples$n) o4, (api.e7.Tuples$n) o6, (api.e7.Tuples$n) o1};
        o1 = api.f7.L.k(o1);
        ((api.s.ConflictCaseManagerImpl) o0).preDefinedCasesForConflictApplications = o1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.s.ConflictCaseManagerImpl) o0).notificationKeysWithInfo = o1;
        o1 = "conflict-notifications";
        o1 = ((api.m3.Threading) o8).b(o1);
        ((api.s.ConflictCaseManagerImpl) o0).notificationsExecutor = o1;
        o1 = api.s.State.Standby;
        ((api.s.ConflictCaseManagerImpl) o0).state = o1;
        o1 = api.s.ConflictCaseManagerImpl$a.$allocate();
        ((api.s.ConflictCaseManagerImpl$a) o1).$init(o0);
        o2 = api.G.FilteringLogUpdatedEvent.class;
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
        ((api.m3.Bus$e) context).b(notificationManager, iA3, iA4, iA5, protectionSettingsManager);
        o1 = api.s.ConflictCaseManagerImpl$b.$allocate();
        ((api.s.ConflictCaseManagerImpl$b) o1).$init(o0);
        o2 = api.T0.StateInfo.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        notificationManager = o2;
        protectionSettingsManager = o1;
        ((api.m3.Bus$e) context).b(notificationManager, iA3, iA4, iA5, protectionSettingsManager);
        o1 = api.s.ConflictCaseManagerImpl.r;
        o2 = "Conflict Case manager is initialized";
        ((api.C3.Logger) o1).info(o2);
        return;
    }

    /** A5(Ls/c;Ls/d;Ljava/util/List;)Ljava/lang/String; */
    public static Object A5(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).Eb(arg2, arg3);
        return arg1;
    }

    /** C7(Ls/c;[Ls/a;)V */
    public static void C7(Object arg1, Object arg2) throws Throwable {
        ((api.s.ConflictCaseManagerImpl) arg1).Ib(arg2);
        return;
    }

    /** D()LC3/n; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.s.ConflictCaseManagerImpl.r;
        return o0;
    }

    /** K1(Ls/c;)LY0/c; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).protectionSettingsManager;
        return arg1;
    }

    /** N6(Ls/c;Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Ls/a; */
    public static Object N6(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).Gb(arg2, arg3);
        return arg1;
    }

    /** O2(Ls/c;)Ls/e; */
    public static Object O2(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).state;
        return arg1;
    }

    /** R0(Ls/c;)Ljava/util/HashMap; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).notificationKeysWithInfo;
        return arg1;
    }

    /** S2(Ls/c;)LE1/c; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).storage;
        return arg1;
    }

    /** T9(Ls/c;LG/o;)V */
    public static void T9(Object arg1, Object arg2) throws Throwable {
        ((api.s.ConflictCaseManagerImpl) arg1).Jb(arg2);
        return;
    }

    /** U0(Ls/c;)LG0/c; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).notificationManager;
        return arg1;
    }

    /** c2(Ls/c;Ls/d;)Ljava/lang/String; */
    public static Object c2(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).Cb(arg2);
        return arg1;
    }

    /** e2(Ls/c;)Ljava/util/Set; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).getShownNotificationUniqueIds();
        return arg1;
    }

    /** fa(Ls/c;LT0/i;)V */
    public static void fa(Object arg1, Object arg2) throws Throwable {
        ((api.s.ConflictCaseManagerImpl) arg1).Kb(arg2);
        return;
    }

    /** o7(Ls/c;)[Ls/a; */
    public static Object o7(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).Hb();
        return arg1;
    }

    /** s6(Ls/c;Ls/d;)Ljava/lang/String; */
    public static Object s6(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).Fb(arg2);
        return arg1;
    }

    /** wb(Ls/c;Ls/e;)V */
    public static void wb(Object arg1, Object arg2) throws Throwable {
        ((api.s.ConflictCaseManagerImpl) arg1).state = arg2;
        return;
    }

    /** z(Ls/c;)Lh/d; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.s.ConflictCaseManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** Ab()LS/c; */
    public static Object Ab(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.S.ConflictCaseSettingsImpExData.$allocate();
        o1 = ((api.s.ConflictCaseManagerImpl) self).storage;
        o1 = ((api.E1.ConflictCaseSettingsStorage) o1).a();
        ((api.S.ConflictCaseSettingsImpExData) o0).$init(o1);
        return o0;
    }

    /** Bb(Landroid/content/Context;)Ljava/util/Set; */
    public static Object Bb(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = ((api.s.ConflictCaseManagerImpl) self).localization;
                    o1 = api.s.ConflictCaseManagerImpl.r;
                    o0 = api.F5.LocalizationExtensions.a(o0, context, o1);
                    o0 = api.f7.q.X0(o0);
                    o1 = ((api.s.ConflictCaseManagerImpl) self).localization;
                    o1 = ((api.F5.Localization) o1).a();
                    o1 = ((api.F5.LocaleInfo) o1).a();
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

    /** Cb(Ls/d;)Ljava/lang/String; */
    public static Object Cb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s.ConflictCaseManagerImpl$f.a;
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
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).links;
                    arg1 = ((api.D1.Links) arg1).p();
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).links;
                    arg1 = ((api.D1.Links) arg1).G();
                    block = 7; continue;
                case 6:
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).links;
                    arg1 = ((api.D1.Links) arg1).L();
                case 7:
                    return arg1;
            }
        }
    }

    /** Db()Ljava/util/Set; */
    public static Object getShownNotificationUniqueIds(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).storage;
                    o0 = ((api.E1.ConflictCaseSettingsStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).assistant;
                    o0 = ((api.s.ConflictCaseManagerImpl$c) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** Eb(Ls/d;Ljava/util/List;)Ljava/lang/String; */
    public static Object Eb(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s.ConflictCaseManagerImpl$f.a;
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
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.l.d5;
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
                    arg2 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg1 = ((api.android.content.Context) arg1).getString(i0, arg2);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).context;
                    iA2 = api.e.l.a5;
                    arg1 = ((api.android.content.Context) arg1).getString(iA2);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.l.Z4;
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
                    arg2 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg1 = ((api.android.content.Context) arg1).getString(i0, arg2);
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }

    /** Fb(Ls/d;)Ljava/lang/String; */
    public static Object Fb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s.ConflictCaseManagerImpl$f.a;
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
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.l.e5;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.l.b5;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.s.ConflictCaseManagerImpl) self).context;
                    i0 = api.e.l.c5;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }

    /** Gb(Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Ls/a; */
    public static Object Gb(Object self, Object browser, Object routingMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).getShownNotificationUniqueIds();
                    i0 = ((api.java.util.Set) o0).contains(browser);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    routingMode = api.s.ConflictCaseManagerImpl.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "App conflict notification for ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(browser);
                    browser = " was shown earlier";
                    ((api.java.lang.StringBuilder) o0).append(browser);
                    browser = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) routingMode).debug(browser);
                    block = 6; continue;
                case 2:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).preDefinedCasesForUnsupportedBrowsers;
                    browser = ((api.java.util.Map) o0).get(browser);
                    browser = bridge.Runtime.cast(browser, api.s.ConflictCases$c.class);
                    if (browser == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.s.ConflictCases$c) browser).getRoutingMode();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.s.ConflictCases$c) browser).getRoutingMode();
                    if (o0 != routingMode) { block = 6; continue; }
                case 5:
                    o1 = browser;
                case 6:
                    return o1;
            }
        }
    }

    /** Hb()[Ls/a; */
    public static Object Hb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).appsProvider;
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
                    o4 = ((api.s.ConflictCaseManagerImpl) self).getShownNotificationUniqueIds();
                    o5 = ((api.h.AppsProvider$d) o3).b();
                    i4 = ((api.java.util.Set) o4).contains(o5);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = api.s.ConflictCaseManagerImpl.r;
                    o3 = ((api.h.AppsProvider$d) o3).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "App conflict notification for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o3 = " was shown earlier";
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o4).debug(o3);
                    block = 13; continue;
                case 4:
                    o4 = ((api.s.ConflictCaseManagerImpl) self).preDefinedCasesForConflictApplications;
                    o3 = ((api.h.AppsProvider$d) o3).b();
                    o3 = ((api.java.util.Map) o4).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.s.ConflictCases.class);
                    i4 = (o3 instanceof api.s.ConflictCases$a ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 5:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.s.ConflictCases$a.class);
                    o6 = ((api.s.ConflictCases$a) o4).getRoutingMode();
                    if (o6 == null) { block = 12; continue; }
                case 6:
                    o4 = ((api.s.ConflictCases$a) o4).getRoutingMode();
                    o6 = ((api.s.ConflictCaseManagerImpl) self).protectionSettingsManager;
                    o6 = ((api.Y0.ProtectionSettingsManager) o6).w3();
                    if (o4 != o6) { block = 13; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    i4 = (o3 instanceof api.s.ConflictCases$b ? 1 : 0);
                    if (i4 == 0) { block = 13; continue; }
                case 9:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.s.ConflictCases$b.class);
                    o6 = ((api.s.ConflictCases$b) o4).getRoutingMode();
                    if (o6 == null) { block = 11; continue; }
                case 10:
                    o6 = ((api.s.ConflictCases$b) o4).getRoutingMode();
                    o7 = ((api.s.ConflictCaseManagerImpl) self).protectionSettingsManager;
                    o7 = ((api.Y0.ProtectionSettingsManager) o7).w3();
                    if (o6 != o7) { block = 13; continue; }
                case 11:
                    o4 = ((api.s.ConflictCases$b) o4).getLanguageCodes();
                    o6 = ((api.s.ConflictCaseManagerImpl) self).context;
                    o6 = ((api.s.ConflictCaseManagerImpl) self).Bb(o6);
                    i4 = ((api.s.ConflictCaseManagerImpl) self).zb(o4, o6);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    o5 = o3;
                case 13:
                    if (o5 == null) { block = 1; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 1; continue;
                case 15:
                    o0 = new api.s.ConflictCases[i1];
                    o0 = ((api.java.util.Collection) o2).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.s.ConflictCases[].class);
                    return o0;
            }
        }
    }

    /** Ib([Ls/a;)V */
    public static void Ib(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.f7.i.G(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.s.ConflictCases.class);
                    o1 = ((api.s.ConflictCases) o0).a();
                    o2 = ((api.s.ConflictCases) o0).b();
                    o0 = ((api.s.ConflictCaseManagerImpl) self).Lb(o0);
                    ((api.s.ConflictCaseManagerImpl) self).Mb(o1, o2, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** Jb(LG/o;)V */
    public static void Jb(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.s.ConflictCaseManagerImpl) self).notificationsExecutor;
        o1 = api.s.ConflictCaseManagerImpl$h.$allocate();
        ((api.s.ConflictCaseManagerImpl$h) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Kb(LT0/i;)V */
    public static void Kb(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.s.ConflictCaseManagerImpl) self).notificationsExecutor;
        o1 = api.s.ConflictCaseManagerImpl$i.$allocate();
        ((api.s.ConflictCaseManagerImpl$i) o1).$init(stateInfo, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Lb(Ls/a;)Ljava/lang/String; */
    public static Object Lb(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.s.ConflictCases$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.s.ConflictCases$c.class);
                    arg1 = ((api.s.ConflictCases$c) arg1).getSuspiciousApp();
                    arg1 = ((api.s.SuspiciousApp) arg1).a();
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.s.ConflictCases$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.s.ConflictCases$a.class);
                    arg1 = ((api.s.ConflictCases$a) arg1).getSuspiciousApp();
                    arg1 = ((api.s.SuspiciousApp) arg1).a();
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.s.ConflictCases$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.s.ConflictCases$b.class);
                    arg1 = ((api.s.ConflictCases$b) arg1).getSuspiciousApp();
                    arg1 = ((api.s.SuspiciousApp) arg1).a();
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** Mb(Ljava/lang/String;Ls/d;Ljava/lang/String;)V */
    public static void Mb(Object self, Object caseDescription, Object notificationKey, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s.ConflictCaseManagerImpl.r;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The conflict case \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(caseDescription);
                    caseDescription = "\' is occurred, let\'s show the notification";
                    ((api.java.lang.StringBuilder) o1).append(caseDescription);
                    caseDescription = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(caseDescription);
                    caseDescription = ((api.s.ConflictCaseManagerImpl) self).notificationKeysWithInfo;
                    caseDescription = ((api.java.util.HashMap) caseDescription).get(notificationKey);
                    caseDescription = bridge.Runtime.cast(caseDescription, api.s.ConflictCaseManagerImpl$e.class);
                    if (caseDescription == null) { block = 2; continue; }
                case 1:
                    caseDescription = ((api.s.ConflictCaseManagerImpl$e) caseDescription).getPackageNames();
                    if (caseDescription != null) { block = 3; continue; }
                case 2:
                    caseDescription = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) caseDescription).$init();
                case 3:
                    if (packageName == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.Set) caseDescription).add(packageName);
                case 5:
                    o3 = ((api.s.ConflictCaseManagerImpl) self).yb(notificationKey, caseDescription);
                    packageName = ((api.s.ConflictCaseManagerImpl) self).notificationKeysWithInfo;
                    packageName = ((api.java.util.HashMap) packageName).get(notificationKey);
                    packageName = bridge.Runtime.cast(packageName, api.s.ConflictCaseManagerImpl$e.class);
                    if (packageName != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).notificationManager;
                    o1 = api.G0.ChannelInfo.AppConflict;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    iA3 = 0;
                    packageName = null;
                    o2 = o3;
                    o3 = packageName;
                    packageName = api.S4.NotificationManager$a.b(o0, o1, o2, o3, i4, o5);
                    o0 = ((api.s.ConflictCaseManagerImpl) self).notificationKeysWithInfo;
                    o1 = api.s.ConflictCaseManagerImpl$e.$allocate();
                    ((api.s.ConflictCaseManagerImpl$e) o1).$init(packageName, caseDescription);
                    ((api.java.util.Map) o0).put(notificationKey, o1);
                    block = 8; continue;
                case 7:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).notificationManager;
                    o1 = api.G0.ChannelInfo.AppConflict;
                    o2 = ((api.s.ConflictCaseManagerImpl$e) packageName).getNotificationId();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.S4.NotificationManager$a.c(o0, o1, o2, o3, o4, i5, o6);
                case 8:
                    return;
            }
        }
    }

    /** U7([Ljava/lang/String;)V */
    public static void U7(Object self, Object packageNames) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.g(packageNames, o0);
        o0 = ((api.s.ConflictCaseManagerImpl) self).notificationsExecutor;
        o1 = api.s.ConflictCaseManagerImpl$j.$allocate();
        ((api.s.ConflictCaseManagerImpl$j) o1).$init(packageNames, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.S.ConflictCaseSettingsImpExData.class);
        ((api.s.ConflictCaseManagerImpl) self).xb(arg1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s.ConflictCaseManagerImpl) self).Ab();
        return o0;
    }

    /** xb(LS/c;)V */
    public static void xb(Object self, Object params) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    params = ((api.S.ConflictCaseSettingsImpExData) params).b();
                    if (params == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.s.ConflictCaseManagerImpl) self).storage;
                    ((api.E1.ConflictCaseSettingsStorage) o0).b(params);
                case 2:
                    return;
            }
        }
    }

    /** yb(Ls/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2; */
    public static Object yb(Object self, Object notificationKey, Object packageNames) throws Throwable {
        Object o0 = null;
        o0 = api.s.ConflictCaseManagerImpl$g.$allocate();
        ((api.s.ConflictCaseManagerImpl$g) o0).$init(self, notificationKey, packageNames);
        return o0;
    }

    /** zb(Ljava/util/List;Ljava/util/Set;)Z */
    public static int zb(Object self, Object excludeCodes, Object locales) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "excludeCodes";
                    api.kotlin.jvm.internal.Intrinsics.g(excludeCodes, o0);
                    o0 = "locales";
                    api.kotlin.jvm.internal.Intrinsics.g(locales, o0);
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
                    i3 = api.N8.o.x(o3, o0, i4);
                    if (i3 == 0) { block = 9; continue; }
                case 11:
                    i1 = i4;
                case 12:
                    return i1;
            }
        }
    }
}
