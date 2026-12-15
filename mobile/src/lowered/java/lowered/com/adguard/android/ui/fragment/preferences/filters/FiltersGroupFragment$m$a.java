package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) */
public final class FiltersGroupFragment$m$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.FiltersGroupViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.D(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 4:
                    o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.I2.FiltersGroupViewModel$a) o0).d();
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).i;
                    i3 = api.e.l.Z6;
                    i4 = ((api.I2.FiltersGroupViewModel$a) o0).f();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a) o1).$init(o2, i3, i4);
                    ((api.java.util.List) arg1).add(o1);
                case 6:
                    o1 = ((api.I2.FiltersGroupViewModel$a) o0).e();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    o5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c.$allocate();
                    i6 = ((api.I2.FiltersGroupViewModel$a) o0).f();
                    o7 = ((api.I2.FiltersGroupViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c) o5).$init(o2, o4, i6, o7);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 7; continue;
                case 9:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
