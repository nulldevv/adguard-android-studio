package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$k$a) */
public final class HomeFragment$k$a {
    public int e;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object i;

    /** <init>(ILcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$k$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$k$a) self).i = arg2;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$k$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        ((api.I2.HomeViewModel) arg2).K0();
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.EventName.ShowHiddenStoriesClick;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.TelemetryViewModel) arg2).a(o0, arg1);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.android.view.View) arg2).getLayoutParams();
        iA3 = ((api.com.adguard.android.ui.fragment.HomeFragment$k$a) self).e;
        ((api.android.view.ViewGroup$LayoutParams) arg1).width = iA3;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$k$a) self).i;
        arg3 = api.P1.Y.$allocate();
        ((api.P1.Y) arg3).$init(arg1);
        ((api.android.view.View) arg2).setOnClickListener(arg3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$k$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
