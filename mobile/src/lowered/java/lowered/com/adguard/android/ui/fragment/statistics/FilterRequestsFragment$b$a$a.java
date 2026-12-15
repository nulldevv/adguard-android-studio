package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) */
public final class FilterRequestsFragment$b$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(arg1);
                    ((api.V2.FilterRequestsViewModel$k) arg1).A();
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(o0);
                    o1 = ((api.V2.FilterRequestsViewModel$k) o1).o();
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.Q(o0, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI) arg1).setStateQuietly(o0);
                    arg1 = api.V2.FilterRequestsViewModel$k.k;
                    arg1 = ((api.V2.FilterRequestsViewModel$a) arg1).a();
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) self).e;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.d3.ResourceType.class);
                    o2 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.I(o0);
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.C5.OptionalHolder.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.kotlin.jvm.functions.Function1.class);
                    if (o2 == null) { block = 1; continue; }
                case 4:
                    o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(o0);
                    o3 = ((api.V2.FilterRequestsViewModel$k) o3).j();
                    i1 = ((api.java.util.Set) o3).contains(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.kotlin.jvm.functions.Function1) o2).invoke(o1);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
