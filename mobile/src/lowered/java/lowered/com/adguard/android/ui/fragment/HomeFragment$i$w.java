package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$i$w) */
public final class HomeFragment$i$w {
    /** Lcom/adguard/android/management/protection/PauseDuration; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$i$w.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.EventRefererPage.PauseDurationModal;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.TelemetryViewModel) arg2).b(o0, arg1);
        return;
    }

    /** b(LC4/k;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = "$this$singleChoiceDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = api.e.l.Zb;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$w$a.$allocate();
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) self).e;
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) self).i;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$w$a) o0).$init(o1, o2);
        ((api.C4.SingleChoiceDialogPackager$k) arg1).A(o0);
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) self).i;
        o1 = api.P1.X.$allocate();
        ((api.P1.X) o1).$init(o0);
        ((api.C4.AbstractDialogPackager) arg1).x(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.SingleChoiceDialogPackager$k.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
