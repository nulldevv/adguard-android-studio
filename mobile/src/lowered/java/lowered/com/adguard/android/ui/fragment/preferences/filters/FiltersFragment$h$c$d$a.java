package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$d$a) */
public final class FiltersFragment$h$c$d$a {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$d$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$d$a) o0).$init();
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$d$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Ljava/util/List;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.N4.RecyclerEntities$S.class);
                    i0 = (o0 instanceof api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c ? 1 : 0);
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 4; continue; }
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$d$a) self).a(arg1);
        return arg1;
    }
}
