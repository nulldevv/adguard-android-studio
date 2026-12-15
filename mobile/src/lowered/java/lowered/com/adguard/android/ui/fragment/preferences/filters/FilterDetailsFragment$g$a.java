package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) */
public final class FilterDetailsFragment$g$a {
    /** Lq1/a; */
    public Object e;
    /** Lp1/c; */
    public Object i;
    /** LX4/a; */
    public Object j;

    /** <init>(Lq1/a;Lp1/c;LX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) arg2).setClickable(iA1);
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).e;
                    arg3 = ((api.q1.LocalizationInfo) arg3).b();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).e;
                    o0 = ((api.q1.LocalizationInfo) o0).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).s(arg3, o0);
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).i;
                    iA3 = ((api.p1.FilterTag) arg3).e();
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    iA3 = api.e.e.e3;
                    block = 3; continue;
                case 2:
                    iA3 = api.e.e.K0;
                case 3:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    api.p5.StartImage$a.a(arg2, iA3, iA1, i0, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setStartIconTintByColorStrategy(arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
