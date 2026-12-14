package lowered.com.adguard.android.ui.fragment;

/** com.adguard.android.ui.fragment.HomeFragment$F$a */
public final class HomeFragment$F$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    /** LI2/G$i$a$c; */
    public Object i;
    /** Lt7/a; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$F$a.e(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$F$a.d(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.e.ShieldsDoubledVpnDialog;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.a) arg2).b(o0, arg1);
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;Ly4/b;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$config";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "$queueElementDoneHandler";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        arg1 = ((api.I2.G) arg1).a0();
        ((api.I2.G$j) arg1).g(arg2);
        ((api.t7.a) arg3).invoke();
        return;
    }

    /** c(LC4/b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = api.e.g.h5;
        o1 = api.com.adguard.android.ui.fragment.HomeFragment$F$a$a.e;
        ((api.C4.b) arg1).C(i0, o1);
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$F$a$b.e;
        ((api.C4.b) arg1).A(o0);
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).e;
        o1 = api.P1.g0.$allocate();
        ((api.P1.g0) o1).$init(o0);
        ((api.C4.a) arg1).x(o1);
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).i;
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).j;
        o3 = api.P1.h0.$allocate();
        ((api.P1.h0) o3).$init(o0, o1, o2);
        ((api.C4.a) arg1).w(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$F$a) self).c(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
