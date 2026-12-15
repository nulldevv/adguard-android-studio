package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$c$a) */
public final class HomeFragment$c$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    public int i;
    /** LJ/l; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILJ/l;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$c$a.e(arg1, arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$c$a.d(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        o1 = api.z.EventName.HideHttpsFilteringStoryClick;
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        api.com.adguard.android.ui.fragment.HomeFragment.X(arg1, arg2);
        api.com.adguard.android.ui.fragment.HomeFragment.Q(arg1);
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "$state";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg3 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    o0 = api.z.EventName.EnableHttpsFilteringClick;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
                    ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
                    iA2 = ((api.J.HttpsFilteringState) arg2).getCertificateInstalled();
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = arg1;
                    api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(o0, o1, i2, o3, i4, o5);
                    block = 4; continue;
                case 2:
                    iA1 = ((api.J.HttpsFilteringState) arg2).getHttpsFilteringEnabled();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    iA1 = 1;
                    ((api.I2.HomeViewModel) arg1).C0(iA1);
                case 4:
                    return;
            }
        }
    }

    /** c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.android.view.View) arg2).getContext();
        iA3 = api.e.e.l0;
        i0 = api.e.f.m9;
        o0 = ((api.android.view.View) arg2).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).e;
        i2 = api.e.l.xb;
        o1 = ((api.androidx.fragment.app.Fragment) o1).getString(i2);
        ((api.android.widget.TextView) o0).setText(o1);
        i0 = api.e.f.X5;
        o0 = ((api.android.view.View) arg2).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
        arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, iA3);
        ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
        iA1 = api.e.f.L5;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        arg3 = ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).e;
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
        api.kotlin.jvm.internal.Intrinsics.d(arg1);
        api.W4.VisibilityExtensions.c(arg1);
        o0 = api.P1.o.$allocate();
        ((api.P1.o) o0).$init(arg3);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).j;
        o0 = api.P1.p.$allocate();
        ((api.P1.p) o0).$init(arg1, arg3);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        arg1 = ((api.android.view.View) arg2).getLayoutParams();
        iA2 = ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).i;
        ((api.android.view.ViewGroup$LayoutParams) arg1).width = iA2;
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
