package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.PreferencesFragment$d */
public final class PreferencesFragment$d {
    public String g;
    public String h;
    public String i;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "categoryId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "title";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i2 = api.e.g.q4;
        o3 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$a) o3).$init(arg2, arg3);
        o5 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$b) o5).$init(arg1);
        o6 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$c) o6).$init(arg2, arg3);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).g = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).h = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).i = arg3;
        return;
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).g;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).i;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) self).h;
        return o0;
    }
}
