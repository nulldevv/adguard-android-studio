package lowered.com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) */
public final class CompanyStatisticsFragment$g$a {
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment; */
    public Object i;
    public String j;

    /** <init>(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$networkType";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$companyName";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.L(arg1, arg2, arg3);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    iA2 = api.e.f.i9;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA3 = api.e.l.bB;
                    ((api.android.widget.TextView) arg2).setText(iA3);
                case 2:
                    iA2 = api.e.f.G8;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) self).j;
                    o1 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.g.NetworkTypeForUIExtensions.a(arg2, o1);
                    ((api.android.widget.TextView) arg1).setText(o1);
                    o1 = api.l2.z.$allocate();
                    ((api.l2.z) o1).$init(arg3, arg2, o0);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                case 4:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
