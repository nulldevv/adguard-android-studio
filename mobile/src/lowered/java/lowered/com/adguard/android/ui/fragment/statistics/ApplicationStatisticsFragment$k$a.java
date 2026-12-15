package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) */
public final class ApplicationStatisticsFragment$k$a {
    /** Lcom/adguard/android/storage/DatePeriod; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object i;
    public String j;

    /** <init>(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$datePeriod";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg4);
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.N(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$bind";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    iA2 = api.e.f.G8;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).e;
                    arg3 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    arg2 = api.g.DatePeriodExtensions.a(arg2, arg3);
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).i;
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).e;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).j;
                    o1 = api.l2.r.$allocate();
                    ((api.l2.r) o1).$init(arg2, arg3, o0);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
