package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c) */
public final class FiltersFragment$c {
    public int textId;

    /** <init>(I)V */
    public static void initialize(Object self, int textId) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        i1 = api.e.g.u3;
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$a) o2).$init(textId);
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$b) o4).$init(textId);
        o5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$c) o5).$init(textId);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c) self).textId = textId;
        return;
    }

    /** i()I */
    public static int getTextId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c) self).textId;
        return i0;
    }
}
