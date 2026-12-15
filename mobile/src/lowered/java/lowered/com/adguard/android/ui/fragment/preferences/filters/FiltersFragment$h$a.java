package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$a) */
public final class FiltersFragment$h$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.FiltersViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.I2.FiltersViewModel$a) o0).b();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o2.CatalogRow.class);
                    o3 = ((api.o2.CatalogRow) o3).a();
                    o3 = ((api.o2.SettingDescriptor) o3).getKey();
                    i3 = (o3 instanceof api.o2.SettingKey$c ? 1 : 0);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.o2.CatalogRow.class);
                    o4 = ((api.o2.CatalogRow) o3).a();
                    o5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.D(o0);
                    o3 = ((api.o2.CatalogRow) o3).b();
                    o3 = api.o2.EntityAdapter.a(o4, o5, o3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 9:
                    ((api.java.util.List) arg1).addAll(o2);
                    return;
            }
        }
    }
}
