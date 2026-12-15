package lowered.f2;

/** BrowserHomeFragment.kt (f2.f$a) */
public final class BrowserHomeFragment$a {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lf2/f$a; */
    public static Object[] $VALUES;
    /** Lf2/f$a; */
    public static Object HomeWithTabs;
    /** Lf2/f$a; */
    public static Object HomeWithoutTabs;
    /** Lf2/f$a; */
    public static Object SearchWithSuggestions;
    /** Lf2/f$a; */
    public static Object SearchWithoutSuggestions;

    /** $values()[Lf2/f$a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.f2.BrowserHomeFragment$a.HomeWithoutTabs;
        o1 = api.f2.BrowserHomeFragment$a.HomeWithTabs;
        o2 = api.f2.BrowserHomeFragment$a.SearchWithoutSuggestions;
        o3 = api.f2.BrowserHomeFragment$a.SearchWithSuggestions;
        o0 = new api.f2.BrowserHomeFragment$a[] {(api.f2.BrowserHomeFragment$a) o0, (api.f2.BrowserHomeFragment$a) o1, (api.f2.BrowserHomeFragment$a) o2, (api.f2.BrowserHomeFragment$a) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.f2.BrowserHomeFragment$a.$allocate();
        o1 = "HomeWithoutTabs";
        i2 = 0;
        o2 = null;
        ((api.f2.BrowserHomeFragment$a) o0).$init(o1, i2);
        api.f2.BrowserHomeFragment$a.HomeWithoutTabs = o0;
        o0 = api.f2.BrowserHomeFragment$a.$allocate();
        o1 = "HomeWithTabs";
        i2 = 1;
        ((api.f2.BrowserHomeFragment$a) o0).$init(o1, i2);
        api.f2.BrowserHomeFragment$a.HomeWithTabs = o0;
        o0 = api.f2.BrowserHomeFragment$a.$allocate();
        o1 = "SearchWithoutSuggestions";
        i2 = 2;
        ((api.f2.BrowserHomeFragment$a) o0).$init(o1, i2);
        api.f2.BrowserHomeFragment$a.SearchWithoutSuggestions = o0;
        o0 = api.f2.BrowserHomeFragment$a.$allocate();
        o1 = "SearchWithSuggestions";
        i2 = 3;
        ((api.f2.BrowserHomeFragment$a) o0).$init(o1, i2);
        api.f2.BrowserHomeFragment$a.SearchWithSuggestions = o0;
        o0 = api.f2.BrowserHomeFragment$a.$values();
        api.f2.BrowserHomeFragment$a.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.f2.BrowserHomeFragment$a.$ENTRIES = o0;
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
        o0 = api.f2.BrowserHomeFragment$a.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lf2/f$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.f2.BrowserHomeFragment$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.f2.BrowserHomeFragment$a.class);
        return arg1;
    }

    /** values()[Lf2/f$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.f2.BrowserHomeFragment$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.f2.BrowserHomeFragment$a[].class);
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
