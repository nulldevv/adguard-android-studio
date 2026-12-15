package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$b$a) */
public final class HomeFragment$b$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    public int i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$b$a.e(arg1, arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment;LN4/P$b;LN4/e0$a;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$b$a.d(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/HomeFragment;LN4/P$b;LN4/e0$a;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$assistant";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$this_null";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        arg4 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.EventName.HideBackgroundServicesStoryClick;
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.TelemetryViewModel) arg4).a(o0, o1);
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        arg4 = api.com.adguard.android.model.Card.BackgroundWork;
        ((api.I2.HomeViewModel) arg1).c0(arg4);
        ((api.N4.RecyclerAdapter$b) arg2).l(arg3);
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$openStories";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        arg3 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o0 = api.z.EventName.BackgroundServicesStoryClick;
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        arg3 = api.com.adguard.android.model.Card.BackgroundWork;
        ((api.I2.HomeViewModel) arg1).J0(arg3);
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg3);
        return;
    }

    /** c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "assistant";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.android.view.View) arg2).getContext();
        i1 = api.e.e.n0;
        i2 = api.e.f.m9;
        o2 = ((api.android.view.View) arg2).findViewById(i2);
        o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
        o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).e;
        i4 = api.e.l.yb;
        i5 = 0;
        o5 = null;
        o5 = new api.java.lang.Object[i5];
        i7 = 4;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o3, i4, o5, o6, i7, o8);
        ((api.android.widget.TextView) o2).setText(o3);
        i2 = api.e.f.X5;
        o2 = ((api.android.view.View) arg2).findViewById(i2);
        o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
        o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
        ((api.android.widget.ImageView) o2).setImageDrawable(o0);
        i0 = api.e.f.L5;
        o0 = ((api.android.view.View) arg2).findViewById(i0);
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).e;
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        api.W4.VisibilityExtensions.c(o0);
        o2 = api.P1.m.$allocate();
        ((api.P1.m) o2).$init(o1, arg3, arg1);
        ((api.android.view.View) o0).setOnClickListener(o2);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).j;
        o0 = api.P1.n.$allocate();
        ((api.P1.n) o0).$init(arg1, arg3);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        arg1 = ((api.android.view.View) arg2).getLayoutParams();
        iA2 = ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).i;
        ((api.android.view.ViewGroup$LayoutParams) arg1).width = iA2;
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
