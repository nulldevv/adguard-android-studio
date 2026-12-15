package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) */
public final class FilterRequestsFragment$e$h$a {
    /** Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment; */
    public Object e;
    /** Lh/d$d; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lh/d$d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.G(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).i;
                    arg3 = ((api.h.AppsProvider$d) arg3).b();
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
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).i;
                    arg1 = ((api.h.AppsProvider$d) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
                    iA1 = api.e.e.U0;
                    api.p5.EndImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a$a.$allocate();
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).e;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).i;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a$a) arg1).$init(arg3, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setEndIconClickListener(arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
