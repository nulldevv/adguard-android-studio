package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) */
public final class FiltersGroupFragment$j$a {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object e;
    /** LI2/z$b; */
    public Object i;
    /** Lcom/adguard/android/model/filter/FilterGroup; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LI2/z$b;Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).i;
                    o1 = ((api.I2.FiltersGroupViewModel$b) o1).a();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    ((api.I2.FiltersGroupViewModel) o0).u(o2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).i;
                    o0 = ((api.I2.FiltersGroupViewModel$b) o0).a();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).j;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(o1);
                    i5 = 1;
                    ((api.I2.FiltersGroupViewModel) o4).v(o2, o3, i5);
                    block = 4; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).i;
                    i1 = (o0 instanceof api.I2.FiltersGroupViewModel$b$a ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a) self).j;
                    ((api.I2.FiltersGroupViewModel) o0).t(o1);
                    block = 9; continue;
                case 8:
                    i0 = (o0 instanceof api.I2.FiltersGroupViewModel$b$b ? 1 : 0);
                case 9:
                    return;
            }
        }
    }
}
