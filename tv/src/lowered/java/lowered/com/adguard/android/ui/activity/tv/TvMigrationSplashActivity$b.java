package lowered.com.adguard.android.ui.activity.tv;

/** TvMigrationSplashActivity.kt (com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b) */
public final class TvMigrationSplashActivity$b {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b; */
    public static Object Error;
    /** Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b; */
    public static Object Processing;
    /** Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b; */
    public static Object Success;

    /** $values()[Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Processing;
        o1 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Error;
        o2 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Success;
        o0 = new api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b[] {(api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b) o0, (api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b) o1, (api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$allocate();
        o1 = "Processing";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Processing = o0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$allocate();
        o1 = "Error";
        i2 = 1;
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Error = o0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$allocate();
        o1 = "Success";
        i2 = 2;
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b) o0).$init(o1, i2);
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Success = o0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$values();
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$ENTRIES = o0;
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
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b[].class);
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
