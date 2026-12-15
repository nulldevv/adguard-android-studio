package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) */
public final class FilterRequestsFragment$f$a$a$a {
    /** Ljava/util/List; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment; */
    public Object i;
    /** Ly4/b; */
    public Object j;

    /** <init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ly4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a$a) o1).$init();
                    o0 = api.f7.q.S0(o0, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a) self).j;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o5 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c) o5).$init(o1, o2, o4);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
