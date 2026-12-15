package lowered.com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) */
public final class StatisticsFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment; */
    public Object e;
    /** LW2/b; */
    public Object i;
    /** LC5/a; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;LC5/a;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a.d(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(LC5/a;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.e.e.k0;
                    block = 3; continue;
                case 2:
                    iA0 = api.e.e.h0;
                case 3:
                    return iA0;
            }
        }
    }

    /** d(LC5/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = "$openedHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg6);
                    arg6 = "$view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg6);
                    arg6 = "$assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg6);
                    arg6 = "$this_null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg6);
                    arg6 = "$appCompanies";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg6);
                    arg6 = ((api.C5.Holder) arg1).a();
                    arg6 = bridge.Runtime.cast(arg6, api.java.lang.Boolean.class);
                    iA5 = ((api.java.lang.Boolean) arg6).booleanValue();
                    iA5 = iA5 ^ 1;
                    arg6 = api.java.lang.Boolean.valueOf(iA5);
                    ((api.C5.Holder) arg1).b(arg6);
                    iA5 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a.c(arg1);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.p5.MiddleImage$a.a(arg2, iA5, i2, i0, o1);
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    ((api.N4.RecyclerAdapter$b) arg3).d(arg4, arg5);
                    block = 3; continue;
                case 2:
                    iA0 = ((api.java.util.List) arg5).size();
                    ((api.N4.RecyclerAdapter$b) arg3).m(arg4, iA0);
                case 3:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l6 = 0L, l8 = 0L, l10 = 0L;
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
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment.D(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).i;
                    o1 = ((api.W2.AppStatisticsToShow) o1).d();
                    o0 = ((api.x5.MemCache) o0).i(o1);
                    o0 = bridge.Runtime.cast(o0, api.E5.Icon.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E5.Icon) o0).a();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    api.p5.StartImage$a.b(arg2, o0, i2, i3, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).j;
                    i0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a.c(o0);
                    api.p5.MiddleImage$a.a(arg2, i0, i2, i3, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).i;
                    o0 = ((api.W2.AppStatisticsToShow) o0).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg2).setMiddleTitle2(o0);
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg2).setMiddleTitleSingleLine(i0);
                    o4 = ((api.android.view.View) arg2).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).e;
                    o5 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment.E(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).i;
                    l6 = ((api.W2.AppStatisticsToShow) o0).b();
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).i;
                    l8 = ((api.W2.AppStatisticsToShow) o0).c();
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).i;
                    l10 = ((api.W2.AppStatisticsToShow) o0).e();
                    o0 = api.m2.RequestsStatsSummaryExtensions.a(o4, o5, l6, l8, l10);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg2).setMiddleSummary2(o0);
                    i0 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg2, i0, i2, i3, o1);
                    o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).i;
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a) o0).$init(o1, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg2).setEndIconClickListener(o0);
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).j;
                    o8 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).k;
                    o0 = api.l2.x0.$allocate();
                    o3 = o0;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg1;
                    ((api.l2.x0) o3).$init(o4, o5, o6, o7, o8);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
