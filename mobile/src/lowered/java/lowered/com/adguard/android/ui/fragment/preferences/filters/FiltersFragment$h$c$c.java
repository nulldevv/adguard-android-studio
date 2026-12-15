package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$c) */
public final class FiltersFragment$h$c$c {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$c; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$c) o0).$init();
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$c.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$c) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.util.Collection) arg1).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = ((api.java.util.Collection) arg1).size();
                    i4 = i4 + -1;
                    if (i2 != i4) { block = 4; continue; }
                case 3:
                    i4 = 0;
                    o4 = null;
                    block = 5; continue;
                case 4:
                    i4 = i2 + 1;
                    o4 = api.f7.q.f0(arg1, i4);
                case 5:
                    o4 = bridge.Runtime.cast(o4, api.N4.RecyclerEntities$S.class);
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.N4.RecyclerEntities$S.class);
                    i5 = (o5 instanceof api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c ? 1 : 0);
                    if (i5 == 0) { block = 10; continue; }
                case 6:
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    i5 = (o4 instanceof api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c ? 1 : 0);
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    i4 = (o4 instanceof api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$b ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    ((api.java.util.ArrayList) o0).add(o3);
                case 10:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 11:
                    ((api.java.util.List) arg1).removeAll(o0);
                    return;
            }
        }
    }
}
