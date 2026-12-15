package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$H$a) */
public final class HomeFragment$H$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object i;
    /** LI2/G$i$c; */
    public Object j;
    /** Lt7/a; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/fragment/app/FragmentActivity;LI2/G$i$c;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$c;Lt7/a;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$H$a.d(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$H$a.e(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$c;Lt7/a;Ly4/b;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$config";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$queueElementDoneHandler";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        arg1 = ((api.I2.HomeViewModel) arg1).getQueueDialogsHandler();
        ((api.I2.HomeViewModel$j) arg1).g(arg2);
        ((api.t7.Functions$a) arg3).invoke();
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.EventRefererPage.UpAdRunningDialog;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.TelemetryViewModel) arg2).b(o0, arg1);
        return;
    }

    /** c(LC4/b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.g.l5;
        ((api.C4.DefaultDialogPackager$b) arg1).B(i0);
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$H$a$a.$allocate();
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).e;
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).i;
        ((api.com.adguard.android.ui.fragment.HomeFragment$H$a$a) o0).$init(o1, o2);
        ((api.C4.DefaultDialogPackager$b) arg1).A(o0);
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).j;
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).k;
        o3 = api.P1.o0.$allocate();
        ((api.P1.o0) o3).$init(o0, o1, o2);
        ((api.C4.AbstractDialogPackager) arg1).w(o3);
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).e;
        o1 = api.P1.p0.$allocate();
        ((api.P1.p0) o1).$init(o0);
        ((api.C4.AbstractDialogPackager) arg1).x(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$H$a) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
