package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) */
public final class ApplicationStatisticsFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object e;
    public String i;
    public String j;
    /** LV2/e$a; */
    public Object k;
    public int l;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;LV2/e$a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILandroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILandroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        iA2 = api.e.f.l4;
        arg3 = new int[] {iA2};
        i0 = api.e.f.m4;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = "uid";
        ((api.android.os.BaseBundle) o1).putInt(o2, arg2);
        oA1 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.J(arg1, arg3, i0, o1);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.C(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).i;
                    arg1 = ((api.x5.MemCache) arg1).i(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.Icon.class);
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E5.Icon) arg1).a();
                    block = 3; continue;
                case 2:
                    arg1 = arg3;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII) arg2).setMiddleTitle(arg1);
                    iA1 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    i2 = ((api.V2.ApplicationStatisticsViewModel$a) o2).e();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    i3 = ((api.V2.ApplicationStatisticsViewModel$a) o3).a();
                    iA1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.x(arg1, i2, i3);
                    api.p5.FirstBottomImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    i2 = ((api.V2.ApplicationStatisticsViewModel$a) o2).e();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    i3 = ((api.V2.ApplicationStatisticsViewModel$a) o3).d();
                    iA1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.z(arg1, i2, i3);
                    api.p5.SecondBottomImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    i2 = ((api.V2.ApplicationStatisticsViewModel$a) o2).e();
                    iA1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.B(arg1, i2);
                    api.p5.ThirdBottomImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    i2 = ((api.V2.ApplicationStatisticsViewModel$a) o2).e();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    i3 = ((api.V2.ApplicationStatisticsViewModel$a) o3).f();
                    iA1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.A(arg1, i2, i3);
                    api.p5.FourthBottomImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).k;
                    iA1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.y(arg1, o2);
                    api.p5.FifthBottomImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).e;
                    iA3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).l;
                    o0 = api.l2.p.$allocate();
                    ((api.l2.p) o0).$init(arg1, iA3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
