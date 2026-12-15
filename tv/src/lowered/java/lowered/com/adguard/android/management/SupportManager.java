package lowered.com.adguard.android.management;

/** SupportManager.kt (com.adguard.android.management.SupportManager) */
public final class SupportManager {
    /** Lcom/adguard/android/management/SupportManager$a; */
    public static Object k;
    /** LF2/n; */
    public static Object l;
    /** Landroid/content/Context; */
    public Object context;
    /** Ls1/h; */
    public Object links;
    /** Lp1/g; */
    public Object supportFeedback;
    /** LU0/a; */
    public Object settingsManager;
    /** Ll0/a; */
    public Object logDataManager;
    /** Ls1/a; */
    public Object configurations;
    /** LB4/f; */
    public Object localization;
    /** Lp2/e; */
    public Object bus;
    /** LT2/a; */
    public Object httpClient;
    /** Lp2/M; */
    public Object threading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.management.SupportManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.management.SupportManager$a) o0).$init(o1);
        api.com.adguard.android.management.SupportManager.k = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.com.adguard.android.management.SupportManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.com.adguard.android.management.SupportManager.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/h;Lp1/g;LU0/a;Ll0/a;Ls1/a;LB4/f;Lp2/e;LT2/a;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object links, Object supportFeedback, Object settingsManager, Object logDataManager, Object configurations, Object localization, Object bus, Object httpClient, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(links, o0);
        o0 = "supportFeedback";
        api.kotlin.jvm.internal.Intrinsics.f(supportFeedback, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(settingsManager, o0);
        o0 = "logDataManager";
        api.kotlin.jvm.internal.Intrinsics.f(logDataManager, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(configurations, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.f(httpClient, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.management.SupportManager) self).context = context;
        ((api.com.adguard.android.management.SupportManager) self).links = links;
        ((api.com.adguard.android.management.SupportManager) self).supportFeedback = supportFeedback;
        ((api.com.adguard.android.management.SupportManager) self).settingsManager = settingsManager;
        ((api.com.adguard.android.management.SupportManager) self).logDataManager = logDataManager;
        ((api.com.adguard.android.management.SupportManager) self).configurations = configurations;
        ((api.com.adguard.android.management.SupportManager) self).localization = localization;
        ((api.com.adguard.android.management.SupportManager) self).bus = bus;
        ((api.com.adguard.android.management.SupportManager) self).httpClient = httpClient;
        ((api.com.adguard.android.management.SupportManager) self).threading = threading;
        return;
    }

    /** a(Lcom/adguard/android/management/SupportManager;)Lp2/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).bus;
        return arg1;
    }

    /** b(Lcom/adguard/android/management/SupportManager;)Ls1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).configurations;
        return arg1;
    }

    /** c(Lcom/adguard/android/management/SupportManager;)LT2/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).httpClient;
        return arg1;
    }

    /** d()LF2/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.SupportManager.l;
        return o0;
    }

    /** e(Lcom/adguard/android/management/SupportManager;)Ls1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).links;
        return arg1;
    }

    /** f(Lcom/adguard/android/management/SupportManager;)LB4/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).localization;
        return arg1;
    }

    /** g(Lcom/adguard/android/management/SupportManager;)Ll0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).logDataManager;
        return arg1;
    }

    /** h(Lcom/adguard/android/management/SupportManager;)LU0/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).settingsManager;
        return arg1;
    }

    /** i()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).context;
        return o0;
    }

    /** j(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V */
    public static void j(Object self, Object email, Object message, int sendDebugInfo, Object feedbackType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o3 = "email";
                    api.kotlin.jvm.internal.Intrinsics.f(email, o3);
                    o3 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(message, o3);
                    o3 = "feedbackType";
                    api.kotlin.jvm.internal.Intrinsics.f(feedbackType, o3);
                    o3 = api.J.Category.getEntries();
                    o3 = api.n6.q.Z0(o3);
                    o4 = api.J.Category.Filters;
                    o3 = api.n6.q.E0(o3, o4);
                    o4 = api.J.Category.LicenseInfo;
                    o3 = api.n6.q.E0(o3, o4);
                    o3 = api.n6.q.d1(o3);
                    if (sendDebugInfo == 0) { block = 3; continue; }
                case 1:
                    o4 = api.l0.LogDataManager$e$g.$allocate();
                    ((api.l0.LogDataManager$e$g) o4).$init(o3);
                    i3 = 6;
                    o3 = new api.l0.LogDataManager$e[i3];
                    o5 = api.l0.LogDataManager$e$e.a;
                    ((Object[]) o3)[i2] = o5;
                    o2 = api.l0.LogDataManager$e$i.a;
                    ((Object[]) o3)[i1] = o2;
                    o1 = api.l0.LogDataManager$e$h.a;
                    ((Object[]) o3)[i0] = o1;
                    o0 = api.l0.LogDataManager$e$d.a;
                    i1 = 3;
                    ((Object[]) o3)[i1] = o0;
                    o0 = api.l0.LogDataManager$e$a.a;
                    i1 = 4;
                    ((Object[]) o3)[i1] = o0;
                    i0 = 5;
                    ((Object[]) o3)[i0] = o4;
                    o0 = api.n6.V.i(o3);
                case 2:
                    o4 = o0;
                    block = 4; continue;
                case 3:
                    o4 = api.l0.LogDataManager$e$g.$allocate();
                    ((api.l0.LogDataManager$e$g) o4).$init(o3);
                    o0 = new api.l0.LogDataManager$e[i0];
                    o3 = api.l0.LogDataManager$e$i.a;
                    ((Object[]) o0)[i2] = o3;
                    ((Object[]) o0)[i1] = o4;
                    o0 = api.n6.V.i(o0);
                    block = 2; continue;
                case 4:
                    o0 = ((api.com.adguard.android.management.SupportManager) self).threading;
                    o0 = ((api.p2.Threading) o0).getBackground();
                    o8 = api.com.adguard.android.management.SupportManager$c.$allocate();
                    o1 = o8;
                    o2 = self;
                    i3 = sendDebugInfo;
                    o5 = email;
                    o6 = feedbackType;
                    o7 = message;
                    ((api.com.adguard.android.management.SupportManager$c) o1).$init(o2, i3, o4, o5, o6, o7);
                    ((api.p2.WorkExecutor$O) o0).a(o8);
                    return;
            }
        }
    }

    /** k(Ljava/lang/String;)V */
    public static void setBugReport(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).supportFeedback;
        ((api.p1.SupportFeedbackStorage) o0).b(arg1);
        return;
    }

    /** l(Ljava/lang/String;)V */
    public static void setFeatureRequest(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).supportFeedback;
        ((api.p1.SupportFeedbackStorage) o0).a(arg1);
        return;
    }
}
