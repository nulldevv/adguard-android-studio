package lowered.com.adguard.android.management;

/** SupportManager.kt (com.adguard.android.management.SupportManager) */
public final class SupportManager {
    /** Lcom/adguard/android/management/SupportManager$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** Landroid/content/Context; */
    public Object context;
    /** LD1/h; */
    public Object links;
    /** LA1/g; */
    public Object supportFeedback;
    /** La1/a; */
    public Object settingsManager;
    /** Lq0/a; */
    public Object logDataManager;
    /** LD1/a; */
    public Object configurations;
    /** LF5/f; */
    public Object localization;
    /** Lm3/e; */
    public Object bus;
    /** LQ3/a; */
    public Object httpClient;
    /** Lm3/N; */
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
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.management.SupportManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.management.SupportManager.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LD1/h;LA1/g;La1/a;Lq0/a;LD1/a;LF5/f;Lm3/e;LQ3/a;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object links, Object supportFeedback, Object settingsManager, Object logDataManager, Object configurations, Object localization, Object bus, Object httpClient, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "supportFeedback";
        api.kotlin.jvm.internal.Intrinsics.g(supportFeedback, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "logDataManager";
        api.kotlin.jvm.internal.Intrinsics.g(logDataManager, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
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

    /** a(Lcom/adguard/android/management/SupportManager;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).bus;
        return arg1;
    }

    /** b(Lcom/adguard/android/management/SupportManager;)LD1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).configurations;
        return arg1;
    }

    /** c(Lcom/adguard/android/management/SupportManager;)LQ3/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).httpClient;
        return arg1;
    }

    /** d()LC3/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.SupportManager.l;
        return o0;
    }

    /** e(Lcom/adguard/android/management/SupportManager;)LD1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).links;
        return arg1;
    }

    /** f(Lcom/adguard/android/management/SupportManager;)LF5/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).localization;
        return arg1;
    }

    /** g(Lcom/adguard/android/management/SupportManager;)Lq0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).logDataManager;
        return arg1;
    }

    /** h(Lcom/adguard/android/management/SupportManager;)La1/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).settingsManager;
        return arg1;
    }

    /** i()Ljava/lang/String; */
    public static Object getBugReport(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).supportFeedback;
        o0 = ((api.A1.SupportFeedbackStorage) o0).a();
        return o0;
    }

    /** j()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).context;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object getFeatureRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).supportFeedback;
        o0 = ((api.A1.SupportFeedbackStorage) o0).b();
        return o0;
    }

    /** l(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V */
    public static void l(Object self, Object email, Object message, int sendDebugInfo, Object feedbackType) throws Throwable {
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
                    api.kotlin.jvm.internal.Intrinsics.g(email, o3);
                    o3 = "message";
                    api.kotlin.jvm.internal.Intrinsics.g(message, o3);
                    o3 = "feedbackType";
                    api.kotlin.jvm.internal.Intrinsics.g(feedbackType, o3);
                    o3 = api.L.Category.getEntries();
                    o3 = api.f7.q.Z0(o3);
                    o4 = api.L.Category.Filters;
                    o3 = api.f7.q.E0(o3, o4);
                    o4 = api.L.Category.LicenseInfo;
                    o3 = api.f7.q.E0(o3, o4);
                    o3 = api.f7.q.d1(o3);
                    if (sendDebugInfo == 0) { block = 3; continue; }
                case 1:
                    o4 = api.q0.LogDataManager$h$g.$allocate();
                    ((api.q0.LogDataManager$h$g) o4).$init(o3);
                    i3 = 6;
                    o3 = new api.q0.LogDataManager$h[i3];
                    o5 = api.q0.LogDataManager$h$e.a;
                    ((Object[]) o3)[i2] = o5;
                    o2 = api.q0.LogDataManager$h$i.a;
                    ((Object[]) o3)[i1] = o2;
                    o1 = api.q0.LogDataManager$h$h.a;
                    ((Object[]) o3)[i0] = o1;
                    o0 = api.q0.LogDataManager$h$d.a;
                    i1 = 3;
                    ((Object[]) o3)[i1] = o0;
                    o0 = api.q0.LogDataManager$h$a.a;
                    i1 = 4;
                    ((Object[]) o3)[i1] = o0;
                    i0 = 5;
                    ((Object[]) o3)[i0] = o4;
                    o0 = api.f7.V.i(o3);
                case 2:
                    o4 = o0;
                    block = 4; continue;
                case 3:
                    o4 = api.q0.LogDataManager$h$g.$allocate();
                    ((api.q0.LogDataManager$h$g) o4).$init(o3);
                    o0 = new api.q0.LogDataManager$h[i0];
                    o3 = api.q0.LogDataManager$h$i.a;
                    ((Object[]) o0)[i2] = o3;
                    ((Object[]) o0)[i1] = o4;
                    o0 = api.f7.V.i(o0);
                    block = 2; continue;
                case 4:
                    o0 = ((api.com.adguard.android.management.SupportManager) self).threading;
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o8 = api.com.adguard.android.management.SupportManager$c.$allocate();
                    o1 = o8;
                    o2 = self;
                    i3 = sendDebugInfo;
                    o5 = email;
                    o6 = feedbackType;
                    o7 = message;
                    ((api.com.adguard.android.management.SupportManager$c) o1).$init(o2, i3, o4, o5, o6, o7);
                    ((api.m3.WorkExecutor$P) o0).d(o8);
                    return;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void setBugReport(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).supportFeedback;
        ((api.A1.SupportFeedbackStorage) o0).d(arg1);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void setFeatureRequest(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).supportFeedback;
        ((api.A1.SupportFeedbackStorage) o0).c(arg1);
        return;
    }
}
