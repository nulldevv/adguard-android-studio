package lowered.com.adguard.android.management;

/** com.adguard.android.management.SupportManager */
public final class SupportManager {
    /** Lcom/adguard/android/management/SupportManager$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** Landroid/content/Context; */
    public Object a;
    /** LD1/h; */
    public Object b;
    /** LA1/g; */
    public Object c;
    /** La1/a; */
    public Object d;
    /** Lq0/a; */
    public Object e;
    /** LD1/a; */
    public Object f;
    /** LF5/f; */
    public Object g;
    /** Lm3/e; */
    public Object h;
    /** LQ3/a; */
    public Object i;
    /** Lm3/N; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.management.SupportManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.management.SupportManager$a) o0).$init(o1);
        api.com.adguard.android.management.SupportManager.k = o0;
        o0 = api.C3.q.a;
        o1 = api.com.adguard.android.management.SupportManager.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.com.adguard.android.management.SupportManager.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LD1/h;LA1/g;La1/a;Lq0/a;LD1/a;LF5/f;Lm3/e;LQ3/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "supportFeedback";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "logDataManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.management.SupportManager) self).a = arg1;
        ((api.com.adguard.android.management.SupportManager) self).b = arg2;
        ((api.com.adguard.android.management.SupportManager) self).c = arg3;
        ((api.com.adguard.android.management.SupportManager) self).d = arg4;
        ((api.com.adguard.android.management.SupportManager) self).e = arg5;
        ((api.com.adguard.android.management.SupportManager) self).f = arg6;
        ((api.com.adguard.android.management.SupportManager) self).g = arg7;
        ((api.com.adguard.android.management.SupportManager) self).h = arg8;
        ((api.com.adguard.android.management.SupportManager) self).i = arg9;
        ((api.com.adguard.android.management.SupportManager) self).j = arg10;
        return;
    }

    /** a(Lcom/adguard/android/management/SupportManager;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).h;
        return arg1;
    }

    /** b(Lcom/adguard/android/management/SupportManager;)LD1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).f;
        return arg1;
    }

    /** c(Lcom/adguard/android/management/SupportManager;)LQ3/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).i;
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
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).b;
        return arg1;
    }

    /** f(Lcom/adguard/android/management/SupportManager;)LF5/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).g;
        return arg1;
    }

    /** g(Lcom/adguard/android/management/SupportManager;)Lq0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).e;
        return arg1;
    }

    /** h(Lcom/adguard/android/management/SupportManager;)La1/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).d;
        return arg1;
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).c;
        o0 = ((api.A1.g) o0).a();
        return o0;
    }

    /** j()Landroid/content/Context; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).a;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).c;
        o0 = ((api.A1.g) o0).b();
        return o0;
    }

    /** l(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V */
    public static void l(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    api.kotlin.jvm.internal.p.g(arg1, o3);
                    o3 = "message";
                    api.kotlin.jvm.internal.p.g(arg2, o3);
                    o3 = "feedbackType";
                    api.kotlin.jvm.internal.p.g(arg4, o3);
                    o3 = api.L.a.getEntries();
                    o3 = api.f7.q.Z0(o3);
                    o4 = api.L.a.Filters;
                    o3 = api.f7.q.E0(o3, o4);
                    o4 = api.L.a.LicenseInfo;
                    o3 = api.f7.q.E0(o3, o4);
                    o3 = api.f7.q.d1(o3);
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    o4 = api.q0.a$h$g.$allocate();
                    ((api.q0.a$h$g) o4).$init(o3);
                    i3 = 6;
                    o3 = new api.q0.a$h[i3];
                    o5 = api.q0.a$h$e.a;
                    ((Object[]) o3)[i2] = o5;
                    o2 = api.q0.a$h$i.a;
                    ((Object[]) o3)[i1] = o2;
                    o1 = api.q0.a$h$h.a;
                    ((Object[]) o3)[i0] = o1;
                    o0 = api.q0.a$h$d.a;
                    i1 = 3;
                    ((Object[]) o3)[i1] = o0;
                    o0 = api.q0.a$h$a.a;
                    i1 = 4;
                    ((Object[]) o3)[i1] = o0;
                    i0 = 5;
                    ((Object[]) o3)[i0] = o4;
                    o0 = api.f7.V.i(o3);
                case 2:
                    o4 = o0;
                    block = 4; continue;
                case 3:
                    o4 = api.q0.a$h$g.$allocate();
                    ((api.q0.a$h$g) o4).$init(o3);
                    o0 = new api.q0.a$h[i0];
                    o3 = api.q0.a$h$i.a;
                    ((Object[]) o0)[i2] = o3;
                    ((Object[]) o0)[i1] = o4;
                    o0 = api.f7.V.i(o0);
                    block = 2; continue;
                case 4:
                    o0 = ((api.com.adguard.android.management.SupportManager) self).j;
                    o0 = ((api.m3.N) o0).getBackground();
                    o8 = api.com.adguard.android.management.SupportManager$c.$allocate();
                    o1 = o8;
                    o2 = self;
                    i3 = arg3;
                    o5 = arg1;
                    o6 = arg4;
                    o7 = arg2;
                    ((api.com.adguard.android.management.SupportManager$c) o1).$init(o2, i3, o4, o5, o6, o7);
                    ((api.m3.P) o0).d(o8);
                    return;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).c;
        ((api.A1.g) o0).d(arg1);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).c;
        ((api.A1.g) o0).c(arg1);
        return;
    }
}
