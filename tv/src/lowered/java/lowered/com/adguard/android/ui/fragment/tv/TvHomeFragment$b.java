package lowered.com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt (com.adguard.android.ui.fragment.tv.TvHomeFragment$b) */
public final class TvHomeFragment$b {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object Disabled;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object Enabled;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object Enabling;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object Initial;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object Paused;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object PausedDueToThirdPartyVpn;

    /** $values()[Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Initial;
        o1 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Disabled;
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabling;
        o3 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabled;
        o4 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Paused;
        o5 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.PausedDueToThirdPartyVpn;
        o0 = new api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b[] {(api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o0, (api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o1, (api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o2, (api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o3, (api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o4, (api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o5};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$allocate();
        o1 = "Initial";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Initial = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$allocate();
        o1 = "Disabled";
        i2 = 1;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Disabled = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$allocate();
        o1 = "Enabling";
        i2 = 2;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabling = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$allocate();
        o1 = "Enabled";
        i2 = 3;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabled = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$allocate();
        o1 = "Paused";
        i2 = 4;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Paused = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$allocate();
        o1 = "PausedDueToThirdPartyVpn";
        i2 = 5;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.PausedDueToThirdPartyVpn = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$values();
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b[].class);
        return o0;
    }

    /** getDataHash()J */
    public static long getDataHash(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = ((api.java.lang.Enum) self).ordinal();
        l0 = (long) i0;
        return l0;
    }
}
