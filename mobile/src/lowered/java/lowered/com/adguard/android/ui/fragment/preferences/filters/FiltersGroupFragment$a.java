package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a) */
public final class FiltersGroupFragment$a {
    public boolean fullFunctionalityAvailable;
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a) self).h = arg1;
        i1 = api.e.g.N2;
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a) o2).$init(arg2, arg1);
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$b.e;
        o5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$c) o5).$init(arg3);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$A) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a) self).fullFunctionalityAvailable = arg3;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$a;)Z */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a) arg1).fullFunctionalityAvailable;
        return iA0;
    }
}
