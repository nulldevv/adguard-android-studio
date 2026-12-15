package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$g$a) */
public final class HomeFragment$g$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    public int i;
    public int j;
    public int k;
    /** Lcom/adguard/android/model/Card; */
    public Object l;
    /** Lkotlin/jvm/functions/Function1; */
    public Object m;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/model/Card;Lcom/adguard/android/ui/fragment/HomeFragment;LN4/P$b;LN4/e0$a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$g$a.d(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Lcom/adguard/android/model/Card;Lcom/adguard/android/ui/fragment/HomeFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$g$a.e(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(Lcom/adguard/android/model/Card;Lcom/adguard/android/ui/fragment/HomeFragment;LN4/P$b;LN4/e0$a;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = "$card";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
                    arg5 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
                    arg5 = "$assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
                    arg5 = "$this_null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
                    iA4 = 1;
                    arg5 = api.com.adguard.android.ui.fragment.b.a(arg1, iA4);
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg2).f0();
                    ((api.M5.TelemetryViewModel) o0).a(arg5, o1);
                case 2:
                    arg2 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.HomeViewModel) arg2).c0(arg1);
                    ((api.N4.RecyclerAdapter$b) arg3).l(arg4);
                    return;
            }
        }
    }

    /** e(Lcom/adguard/android/model/Card;Lcom/adguard/android/ui/fragment/HomeFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "$card";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "$openStories";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    iA3 = 0;
                    arg4 = null;
                    arg4 = api.com.adguard.android.ui.fragment.b.a(arg1, iA3);
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg2).f0();
                    ((api.M5.TelemetryViewModel) o0).a(arg4, o1);
                case 2:
                    arg2 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.HomeViewModel) arg2).J0(arg1);
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    return;
            }
        }
    }

    /** c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "assistant";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.android.view.View) arg2).getContext();
        i1 = api.e.f.m9;
        o1 = ((api.android.view.View) arg2).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).e;
        i3 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).i;
        i4 = 0;
        o4 = null;
        o4 = new api.java.lang.Object[i4];
        i6 = 4;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
        ((api.android.widget.TextView) o1).setText(o2);
        i1 = api.e.f.X5;
        o1 = ((api.android.view.View) arg2).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
        i2 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).j;
        o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i2);
        ((api.android.widget.ImageView) o1).setImageDrawable(o0);
        i0 = api.e.f.L5;
        o0 = ((api.android.view.View) arg2).findViewById(i0);
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).l;
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).e;
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        api.W4.VisibilityExtensions.c(o0);
        o3 = api.P1.u.$allocate();
        ((api.P1.u) o3).$init(o1, o2, arg3, arg1);
        ((api.android.view.View) o0).setOnClickListener(o3);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).l;
        arg3 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).e;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).m;
        o1 = api.P1.v.$allocate();
        ((api.P1.v) o1).$init(arg1, arg3, o0);
        ((api.android.view.View) arg2).setOnClickListener(o1);
        arg1 = ((api.android.view.View) arg2).getLayoutParams();
        iA2 = ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).k;
        ((api.android.view.ViewGroup$LayoutParams) arg1).width = iA2;
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
