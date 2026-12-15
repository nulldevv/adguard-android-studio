package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) */
public final class LowLevelPreferencesFragment$h$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a) self).j;
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i4 = 0;
                    o4 = null;
                case 3:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.o2.CatalogRow.class);
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 2;
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o7 = ((api.o2.CatalogRow) o5).a();
                    o7 = ((api.o2.SettingDescriptor) o7).getCategory();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o4);
                    if (i7 != 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.o2.CatalogRow) o5).a();
                    o4 = ((api.o2.SettingDescriptor) o4).getCategory();
                    o7 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$c.$allocate();
                    o8 = ((api.o2.CatalogRow) o5).a();
                    o8 = ((api.o2.SettingDescriptor) o8).getCategory();
                    o8 = ((api.o2.SettingCategory) o8).getTitle();
                    o9 = ((api.android.view.View) o2).getContext();
                    o10 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o10);
                    o8 = ((api.o2.SettingText) o8).c(o9);
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$c) o7).$init(o1, o8);
                    ((api.java.util.Collection) o6).add(o7);
                case 6:
                    o7 = ((api.o2.CatalogRow) o5).a();
                    o8 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.D(o1);
                    o5 = ((api.o2.CatalogRow) o5).b();
                    o5 = api.o2.EntityAdapter.a(o7, o8, o5);
                    ((api.java.util.Collection) o6).add(o5);
                    api.f7.q.C(o3, o6);
                    block = 3; continue;
                case 7:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
