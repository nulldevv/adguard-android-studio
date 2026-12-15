package lowered.com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt (com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) */
public final class PreferencesFragment$d {
    public String categoryId;
    public String title;
    public String summary;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object categoryId, Object title, Object summary) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "categoryId";
        api.kotlin.jvm.internal.Intrinsics.g(categoryId, o0);
        o0 = "title";
        api.kotlin.jvm.internal.Intrinsics.g(title, o0);
        i2 = api.e.g.q4;
        o3 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$a) o3).$init(title, summary);
        o5 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$b) o5).$init(categoryId);
        o6 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$c) o6).$init(title, summary);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).categoryId = categoryId;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).title = title;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).summary = summary;
        return;
    }

    /** i()Ljava/lang/String; */
    public static Object getCategoryId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).categoryId;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).summary;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).title;
        return o0;
    }
}
