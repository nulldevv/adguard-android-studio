package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) */
public final class FilterDetailsFragment$h$a {
    /** LX4/a; */
    public Object e;
    public boolean i;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment; */
    public Object j;
    public int k;

    /** <init>(LX4/a;ZLcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;I)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = api.e.e.q2;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setStartIconTintByColorStrategy(arg1);
        iA1 = api.e.l.X6;
        iA3 = api.e.l.W6;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).v(iA1, iA3);
        iA1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).i;
        arg3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a$a.$allocate();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).j;
        i1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).k;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a$a) arg3).$init(o0, i1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).w(iA1, arg3);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).e;
        api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
        iA1 = api.e.l.X6;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setSwitchTalkback(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
