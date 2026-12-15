package lowered.V1;

/** BasePaywallFragment.kt (V1.e$a) */
public final class BasePaywallFragment$a {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LV1/e$a; */
    public static Object[] $VALUES;
    /** LV1/e$a; */
    public static Object ExpiredLicenseOrSubscription;
    /** LV1/e$a; */
    public static Object FreeTrialAvailable;
    /** LV1/e$a; */
    public static Object FreeTrialUnavailable;
    /** LV1/e$a; */
    public static Object Premium;
    /** LV1/e$a; */
    public static Object Trial;
    /** LV1/e$a; */
    public static Object Undefined;

    /** $values()[LV1/e$a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.V1.BasePaywallFragment$a.Undefined;
        o1 = api.V1.BasePaywallFragment$a.FreeTrialUnavailable;
        o2 = api.V1.BasePaywallFragment$a.FreeTrialAvailable;
        o3 = api.V1.BasePaywallFragment$a.Trial;
        o4 = api.V1.BasePaywallFragment$a.Premium;
        o5 = api.V1.BasePaywallFragment$a.ExpiredLicenseOrSubscription;
        o0 = new api.V1.BasePaywallFragment$a[] {(api.V1.BasePaywallFragment$a) o0, (api.V1.BasePaywallFragment$a) o1, (api.V1.BasePaywallFragment$a) o2, (api.V1.BasePaywallFragment$a) o3, (api.V1.BasePaywallFragment$a) o4, (api.V1.BasePaywallFragment$a) o5};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.V1.BasePaywallFragment$a.$allocate();
        o1 = "Undefined";
        i2 = 0;
        o2 = null;
        ((api.V1.BasePaywallFragment$a) o0).$init(o1, i2);
        api.V1.BasePaywallFragment$a.Undefined = o0;
        o0 = api.V1.BasePaywallFragment$a.$allocate();
        o1 = "FreeTrialUnavailable";
        i2 = 1;
        ((api.V1.BasePaywallFragment$a) o0).$init(o1, i2);
        api.V1.BasePaywallFragment$a.FreeTrialUnavailable = o0;
        o0 = api.V1.BasePaywallFragment$a.$allocate();
        o1 = "FreeTrialAvailable";
        i2 = 2;
        ((api.V1.BasePaywallFragment$a) o0).$init(o1, i2);
        api.V1.BasePaywallFragment$a.FreeTrialAvailable = o0;
        o0 = api.V1.BasePaywallFragment$a.$allocate();
        o1 = "Trial";
        i2 = 3;
        ((api.V1.BasePaywallFragment$a) o0).$init(o1, i2);
        api.V1.BasePaywallFragment$a.Trial = o0;
        o0 = api.V1.BasePaywallFragment$a.$allocate();
        o1 = "Premium";
        i2 = 4;
        ((api.V1.BasePaywallFragment$a) o0).$init(o1, i2);
        api.V1.BasePaywallFragment$a.Premium = o0;
        o0 = api.V1.BasePaywallFragment$a.$allocate();
        o1 = "ExpiredLicenseOrSubscription";
        i2 = 5;
        ((api.V1.BasePaywallFragment$a) o0).$init(o1, i2);
        api.V1.BasePaywallFragment$a.ExpiredLicenseOrSubscription = o0;
        o0 = api.V1.BasePaywallFragment$a.$values();
        api.V1.BasePaywallFragment$a.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.V1.BasePaywallFragment$a.$ENTRIES = o0;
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
        o0 = api.V1.BasePaywallFragment$a.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LV1/e$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.V1.BasePaywallFragment$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.V1.BasePaywallFragment$a.class);
        return arg1;
    }

    /** values()[LV1/e$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.V1.BasePaywallFragment$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.V1.BasePaywallFragment$a[].class);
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
