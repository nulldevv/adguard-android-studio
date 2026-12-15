package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$d) */
public final class UpdatesFragment$d {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object Error;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object InProgress;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object Latest;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object NotAvailable;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object Updated;

    /** $values()[Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Latest;
        o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.InProgress;
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Updated;
        o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Error;
        o4 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.NotAvailable;
        o0 = new api.com.adguard.android.ui.fragment.UpdatesFragment$d[] {(api.com.adguard.android.ui.fragment.UpdatesFragment$d) o0, (api.com.adguard.android.ui.fragment.UpdatesFragment$d) o1, (api.com.adguard.android.ui.fragment.UpdatesFragment$d) o2, (api.com.adguard.android.ui.fragment.UpdatesFragment$d) o3, (api.com.adguard.android.ui.fragment.UpdatesFragment$d) o4};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$allocate();
        o1 = "Latest";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$d) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$d.Latest = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$allocate();
        o1 = "InProgress";
        i2 = 1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$d) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$d.InProgress = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$allocate();
        o1 = "Updated";
        i2 = 2;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$d) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$d.Updated = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$allocate();
        o1 = "Error";
        i2 = 3;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$d) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$d.Error = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$allocate();
        o1 = "NotAvailable";
        i2 = 4;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$d) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$d.NotAvailable = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$values();
        api.com.adguard.android.ui.fragment.UpdatesFragment$d.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.UpdatesFragment$d.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.UpdatesFragment$d.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/UpdatesFragment$d; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.UpdatesFragment$d[].class);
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
