package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) */
public final class ApplicationStatisticsFragment$o$a {
    public String e;
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object i;
    public String j;
    public int k;

    /** <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LL4/b;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a.e(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a.d(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** e(LL4/b;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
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
                    iA2 = api.e.f.z9;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).e;
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 3:
                    iA2 = api.e.f.W0;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    if (arg2 == null) { block = 8; continue; }
                case 4:
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).i;
                    arg3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.C(arg3);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).j;
                    arg3 = ((api.x5.MemCache) arg3).i(o0);
                    arg3 = bridge.Runtime.cast(arg3, api.E5.Icon.class);
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.E5.Icon) arg3).a();
                    block = 7; continue;
                case 6:
                    iA3 = 0;
                    arg3 = null;
                case 7:
                    ((api.android.widget.ImageView) arg2).setImageDrawable(arg3);
                case 8:
                    iA2 = api.e.f.n1;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).i;
                    o0 = api.l2.u.$allocate();
                    ((api.l2.u) o0).$init(arg3);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 10:
                    iA2 = api.e.f.i7;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).i;
                    iA3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).k;
                    i0 = api.e.h.b;
                    o1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a) o1).$init(arg2, iA3);
                    arg2 = api.L4.PopupPackager$f.a(arg1, i0, o1);
                    arg3 = api.l2.v.$allocate();
                    ((api.l2.v) arg3).$init(arg2);
                    ((api.android.view.View) arg1).setOnClickListener(arg3);
                case 12:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
