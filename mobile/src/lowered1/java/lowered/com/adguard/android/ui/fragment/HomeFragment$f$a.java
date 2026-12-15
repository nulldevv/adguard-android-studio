package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$f$a) */
public final class HomeFragment$f$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    public boolean i;
    public int j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ZI)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;LN4/P$b;LN4/e0$a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$f$a.d(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment;ZLandroid/content/Context;Landroid/view/View;)V */
    public static void b(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$f$a.e(arg1, arg2, arg3, arg4);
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
        o0 = api.z.EventName.HidePrivateBrowserStoryClick;
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.TelemetryViewModel) arg4).a(o0, o1);
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        arg4 = api.com.adguard.android.model.Card.PrivateBrowser;
        ((api.I2.HomeViewModel) arg1).c0(arg4);
        ((api.N4.RecyclerAdapter$b) arg2).l(arg3);
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment;ZLandroid/content/Context;Landroid/view/View;)V */
    public static void e(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o17 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    o1 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    o2 = api.z.EventName.PrivateBrowserStoryClick;
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
                    ((api.M5.TelemetryViewModel) o0).a(o2, o3);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.g5.Navigation.a;
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
                    o3 = api.x3.BundleExtensions.i(o2, o1);
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.PrivateBrowserOnboardingActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = arg3;
                    api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    block = 3; continue;
                case 2:
                    o9 = api.g5.Navigation.a;
                    o10 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
                    o12 = api.x3.BundleExtensions.i(o0, o1);
                    i16 = 24;
                    i17 = 0;
                    o17 = null;
                    o11 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.class;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0x80000;
                    api.g5.Navigation.x(o9, o10, o11, o12, o13, o14, i15, i16, o17);
                case 3:
                    return;
            }
        }
    }

    /** c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.android.view.View) arg2).getContext();
                    i1 = api.e.e.g2;
                    i2 = api.e.f.m9;
                    o2 = ((api.android.view.View) arg2).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).e;
                    i4 = ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).i;
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    i4 = api.e.l.Bb;
                    block = 3; continue;
                case 2:
                    i4 = api.e.l.Ab;
                case 3:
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
                    o1 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
                    ((api.android.widget.ImageView) o2).setImageDrawable(o1);
                    i1 = api.e.f.L5;
                    o1 = ((api.android.view.View) arg2).findViewById(i1);
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).e;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    api.W4.VisibilityExtensions.c(o1);
                    o3 = api.P1.s.$allocate();
                    ((api.P1.s) o3).$init(o2, arg3, arg1);
                    ((api.android.view.View) o1).setOnClickListener(o3);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).e;
                    iA3 = ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).i;
                    o1 = api.P1.t.$allocate();
                    ((api.P1.t) o1).$init(arg1, iA3, o0);
                    ((api.android.view.View) arg2).setOnClickListener(o1);
                    arg1 = ((api.android.view.View) arg2).getLayoutParams();
                    iA2 = ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).j;
                    ((api.android.view.ViewGroup$LayoutParams) arg1).width = iA2;
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$f$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
