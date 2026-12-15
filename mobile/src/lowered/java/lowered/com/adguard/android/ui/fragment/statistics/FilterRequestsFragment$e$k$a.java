package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) */
public final class FilterRequestsFragment$e$k$a {
    public int e;
    /** Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment; */
    public Object i;
    /** LG/e; */
    public Object j;

    /** <init>(ILcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) self).j = arg3;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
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
                    iA1 = (arg2 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 == null) { block = 9; continue; }
                case 4:
                    iA1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setMiddleTitle(iA1);
                    o1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(arg3);
                    o1 = ((api.V2.FilterRequestsViewModel$k) o1).g();
                    i1 = ((api.java.util.Set) o1).contains(o0);
                    o2 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$a) o2).$init(arg3, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).t(i1, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setCompoundButtonTalkback(iA1);
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA1 = ((int[]) arg1)[i0];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.E(arg3);
                    arg3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$c) arg3).$init(arg2);
                    ((api.C5.OptionalHolder) arg1).e(arg3);
                    block = 9; continue;
                case 8:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.F(arg3);
                    arg3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$b) arg3).$init(arg2);
                    ((api.C5.OptionalHolder) arg1).e(arg3);
                case 9:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
