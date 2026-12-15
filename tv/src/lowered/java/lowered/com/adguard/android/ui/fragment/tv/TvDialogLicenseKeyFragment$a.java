package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogLicenseKeyFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a) */
public final class TvDialogLicenseKeyFragment$a {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a; */
    public static Object InProgress;
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a; */
    public static Object Ready;

    /** $values()[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.Ready;
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.InProgress;
        o0 = new api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a[] {(api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a) o0, (api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.$allocate();
        o1 = "Ready";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.Ready = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.$allocate();
        o1 = "InProgress";
        i2 = 1;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.InProgress = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.$values();
        api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.$ENTRIES = o0;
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
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a[].class);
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
