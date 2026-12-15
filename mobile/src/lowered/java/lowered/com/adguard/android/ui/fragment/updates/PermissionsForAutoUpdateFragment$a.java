package lowered.com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt (com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) */
public final class PermissionsForAutoUpdateFragment$a {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a; */
    public static Object Alarm;
    /** Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a; */
    public static Object Battery;
    public int summary;
    public int title;

    /** $values()[Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.Alarm;
        o1 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.Battery;
        o0 = new api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a[] {(api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) o0, (api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.$allocate();
        i1 = api.e.l.Ng;
        i2 = api.e.l.Mg;
        o3 = "Alarm";
        i4 = 0;
        o4 = null;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) o0).$init(o3, i4, i1, i2);
        api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.Alarm = o0;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.$allocate();
        i1 = api.e.l.Pg;
        i2 = api.e.l.Og;
        o3 = "Battery";
        i4 = 1;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) o0).$init(o3, i4, i1, i2);
        api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.Battery = o0;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.$values();
        api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) self).title = arg3;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) self).summary = arg4;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a[].class);
        return o0;
    }

    /** getSummary()I */
    public static int getSummary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) self).summary;
        return i0;
    }

    /** getTitle()I */
    public static int getTitle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) self).title;
        return i0;
    }
}
