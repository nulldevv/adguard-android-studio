package lowered.com.adguard.android.management;

/** com.adguard.android.management.SupportManager */
public final class SupportManager {
    /** Lcom/adguard/android/management/SupportManager$a; */
    public static Object k;
    /** LF2/n; */
    public static Object l;
    /** Landroid/content/Context; */
    public Object a;
    /** Ls1/h; */
    public Object b;
    /** Lp1/g; */
    public Object c;
    /** LU0/a; */
    public Object d;
    /** Ll0/a; */
    public Object e;
    /** Ls1/a; */
    public Object f;
    /** LB4/f; */
    public Object g;
    /** Lp2/e; */
    public Object h;
    /** LT2/a; */
    public Object i;
    /** Lp2/M; */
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
        o0 = api.F2.q.a;
        o1 = api.com.adguard.android.management.SupportManager.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.com.adguard.android.management.SupportManager.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/h;Lp1/g;LU0/a;Ll0/a;Ls1/a;LB4/f;Lp2/e;LT2/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "supportFeedback";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "logDataManager";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.f(arg9, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg10, o0);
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

    /** a(Lcom/adguard/android/management/SupportManager;)Lp2/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).h;
        return arg1;
    }

    /** b(Lcom/adguard/android/management/SupportManager;)Ls1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).f;
        return arg1;
    }

    /** c(Lcom/adguard/android/management/SupportManager;)LT2/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).i;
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
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).b;
        return arg1;
    }

    /** f(Lcom/adguard/android/management/SupportManager;)LB4/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).g;
        return arg1;
    }

    /** g(Lcom/adguard/android/management/SupportManager;)Ll0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).e;
        return arg1;
    }

    /** h(Lcom/adguard/android/management/SupportManager;)LU0/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.SupportManager) arg1).d;
        return arg1;
    }

    /** i()Landroid/content/Context; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).a;
        return o0;
    }

    /** j(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V */
    public static void j(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    api.kotlin.jvm.internal.p.f(arg1, o3);
                    o3 = "message";
                    api.kotlin.jvm.internal.p.f(arg2, o3);
                    o3 = "feedbackType";
                    api.kotlin.jvm.internal.p.f(arg4, o3);
                    o3 = api.J.a.getEntries();
                    o3 = api.n6.q.Z0(o3);
                    o4 = api.J.a.Filters;
                    o3 = api.n6.q.E0(o3, o4);
                    o4 = api.J.a.LicenseInfo;
                    o3 = api.n6.q.E0(o3, o4);
                    o3 = api.n6.q.d1(o3);
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    o4 = api.l0.a$e$g.$allocate();
                    ((api.l0.a$e$g) o4).$init(o3);
                    i3 = 6;
                    o3 = new api.l0.a$e[i3];
                    o5 = api.l0.a$e$e.a;
                    ((Object[]) o3)[i2] = o5;
                    o2 = api.l0.a$e$i.a;
                    ((Object[]) o3)[i1] = o2;
                    o1 = api.l0.a$e$h.a;
                    ((Object[]) o3)[i0] = o1;
                    o0 = api.l0.a$e$d.a;
                    i1 = 3;
                    ((Object[]) o3)[i1] = o0;
                    o0 = api.l0.a$e$a.a;
                    i1 = 4;
                    ((Object[]) o3)[i1] = o0;
                    i0 = 5;
                    ((Object[]) o3)[i0] = o4;
                    o0 = api.n6.V.i(o3);
                case 2:
                    o4 = o0;
                    block = 4; continue;
                case 3:
                    o4 = api.l0.a$e$g.$allocate();
                    ((api.l0.a$e$g) o4).$init(o3);
                    o0 = new api.l0.a$e[i0];
                    o3 = api.l0.a$e$i.a;
                    ((Object[]) o0)[i2] = o3;
                    ((Object[]) o0)[i1] = o4;
                    o0 = api.n6.V.i(o0);
                    block = 2; continue;
                case 4:
                    o0 = ((api.com.adguard.android.management.SupportManager) self).j;
                    o0 = ((api.p2.M) o0).getBackground();
                    o8 = api.com.adguard.android.management.SupportManager$c.$allocate();
                    o1 = o8;
                    o2 = self;
                    i3 = arg3;
                    o5 = arg1;
                    o6 = arg4;
                    o7 = arg2;
                    ((api.com.adguard.android.management.SupportManager$c) o1).$init(o2, i3, o4, o5, o6, o7);
                    ((api.p2.O) o0).a(o8);
                    return;
            }
        }
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).c;
        ((api.p1.g) o0).b(arg1);
        return;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.SupportManager) self).c;
        ((api.p1.g) o0).a(arg1);
        return;
    }
}
