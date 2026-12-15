package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$G$a$a) */
public final class HomeFragment$G$a$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$G$a$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ly4/b;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$G$a$a.f(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$G$a$a.g(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$G$a$a.e(arg1, arg2, arg3);
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ly4/b;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i0 = api.e.f.t7;
        o0 = ((api.android.view.View) arg2).findViewById(i0);
        o1 = api.P1.m0.$allocate();
        ((api.P1.m0) o1).$init(arg1, arg2, arg3);
        ((api.android.view.View) o0).setOnClickListener(o1);
        i0 = api.e.f.T6;
        arg2 = ((api.android.view.View) arg2).findViewById(i0);
        o0 = api.P1.n0.$allocate();
        ((api.P1.n0) o0).$init(arg1, arg3);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        return;
    }

    /** f(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ly4/b;Landroid/view/View;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        arg4 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.EventName.EnableNotificationsClick;
        o1 = api.z.EventRefererPage.EnableNotificationsModal;
        ((api.M5.TelemetryViewModel) arg4).a(o0, o1);
        arg4 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        arg4 = ((api.I2.HomeViewModel) arg4).getQueueDialogsHandler();
        ((api.I2.HomeViewModel$j) arg4).j();
        api.com.adguard.android.ui.fragment.HomeFragment.R(arg1, arg2);
        ((api.y4.DialogInterface) arg3).dismiss();
        return;
    }

    /** g(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        arg3 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.EventName.DontShowAgainNotificationsClick;
        o1 = api.z.EventRefererPage.EnableNotificationsModal;
        ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        ((api.I2.HomeViewModel) arg1).e0();
        ((api.y4.DialogInterface) arg2).dismiss();
        return;
    }

    /** d(LD4/s;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$G$a$a) self).e;
        o1 = api.P1.l0.$allocate();
        ((api.P1.l0) o1).$init(o0);
        ((api.D4.ViewConfiguration$s) arg1).a(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$G$a$a) self).d(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
