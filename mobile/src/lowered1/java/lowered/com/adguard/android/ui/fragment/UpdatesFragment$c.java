package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$c) */
public final class UpdatesFragment$c {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object Error;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object Hidden;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object InProgress;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object Latest;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object NotAvailable;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object Updated;

    /** $values()[Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Hidden;
        o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Latest;
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.InProgress;
        o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Updated;
        o4 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Error;
        o5 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.NotAvailable;
        o0 = new api.com.adguard.android.ui.fragment.UpdatesFragment$c[] {(api.com.adguard.android.ui.fragment.UpdatesFragment$c) o0, (api.com.adguard.android.ui.fragment.UpdatesFragment$c) o1, (api.com.adguard.android.ui.fragment.UpdatesFragment$c) o2, (api.com.adguard.android.ui.fragment.UpdatesFragment$c) o3, (api.com.adguard.android.ui.fragment.UpdatesFragment$c) o4, (api.com.adguard.android.ui.fragment.UpdatesFragment$c) o5};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$allocate();
        o1 = "Hidden";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$c) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.Hidden = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$allocate();
        o1 = "Latest";
        i2 = 1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$c) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.Latest = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$allocate();
        o1 = "InProgress";
        i2 = 2;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$c) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.InProgress = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$allocate();
        o1 = "Updated";
        i2 = 3;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$c) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.Updated = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$allocate();
        o1 = "Error";
        i2 = 4;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$c) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.Error = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$allocate();
        o1 = "NotAvailable";
        i2 = 5;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$c) o0).$init(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.NotAvailable = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$values();
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.UpdatesFragment$c.$ENTRIES = o0;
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
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.UpdatesFragment$c.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/UpdatesFragment$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.UpdatesFragment$c[].class);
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
