package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogAboutFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) */
public final class TvDialogAboutFragment$b {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b; */
    public static Object Eula;
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b; */
    public static Object PrivacyPolicy;
    public int resId;
    public int titleId;

    /** $values()[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.Eula;
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.PrivacyPolicy;
        o0 = new api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b[] {(api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) o0, (api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.$allocate();
        i1 = api.e.i.a;
        i2 = api.e.j.I2;
        o3 = "Eula";
        i4 = 0;
        o4 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) o0).$init(o3, i4, i1, i2);
        api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.Eula = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.$allocate();
        i1 = api.e.i.c;
        i2 = api.e.j.J2;
        o3 = "PrivacyPolicy";
        i4 = 1;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) o0).$init(o3, i4, i1, i2);
        api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.PrivacyPolicy = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.$values();
        api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) self).resId = arg3;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) self).titleId = arg4;
        return;
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b[].class);
        return o0;
    }

    /** getResId()I */
    public static int getResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) self).resId;
        return i0;
    }

    /** getTitleId()I */
    public static int getTitleId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) self).titleId;
        return i0;
    }
}
