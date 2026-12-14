package lowered.com.adguard.android.ui.fragment.statistics;

/** com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a */
public final class FilterRequestsFragment$e$g$a {
    public int e;
    /** Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment; */
    public Object i;
    /** Ld3/a; */
    public Object j;

    /** <init>(ILcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) self).j = arg3;
        arg1 = 3;
        ((api.kotlin.jvm.internal.r) self).$init(arg1);
        return;
    }

    /** a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg3, arg1);
                    iA1 = (arg2 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI ? 1 : 0);
                    iA3 = 0;
                    arg3 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    block = 3; continue;
                case 2:
                    arg2 = arg3;
                case 3:
                    if (arg2 == null) { block = 7; continue; }
                case 4:
                    iA1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) self).e;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setMiddleTitle(iA1);
                    o2 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(o0);
                    o2 = ((api.V2.k) o2).j();
                    i2 = ((api.java.util.Set) o2).contains(o1);
                    o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$a) o3).$init(o0, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).t(i2, o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setCompoundButtonTalkback(iA1);
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.I(o0);
                    o0 = ((api.java.util.Map) arg1).get(o1);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.C5.b.$allocate();
                    i2 = 1;
                    ((api.C5.b) o0).$init(arg3, i2, arg3);
                    ((api.java.util.Map) arg1).put(o1, o0);
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.C5.b.class);
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$b) arg1).$init(arg2);
                    ((api.C5.b) o0).e(arg1);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.e0$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.P$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
