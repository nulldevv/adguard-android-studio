package lowered.f2;

/** f2.L$g */
public final class L$g {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lf2/L$g; */
    public static Object[] $VALUES;
    /** Lf2/L$g; */
    public static Object InProgress;
    /** Lf2/L$g; */
    public static Object Normal;
    /** Lf2/L$g; */
    public static Object SearchWithSuggestions;
    /** Lf2/L$g; */
    public static Object SearchWithoutSuggestions;

    /** $values()[Lf2/L$g; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.f2.L$g.Normal;
        o1 = api.f2.L$g.SearchWithoutSuggestions;
        o2 = api.f2.L$g.SearchWithSuggestions;
        o3 = api.f2.L$g.InProgress;
        o0 = new api.f2.L$g[] {(api.f2.L$g) o0, (api.f2.L$g) o1, (api.f2.L$g) o2, (api.f2.L$g) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.f2.L$g.$allocate();
        o1 = "Normal";
        i2 = 0;
        o2 = null;
        ((api.f2.L$g) o0).$init(o1, i2);
        api.f2.L$g.Normal = o0;
        o0 = api.f2.L$g.$allocate();
        o1 = "SearchWithoutSuggestions";
        i2 = 1;
        ((api.f2.L$g) o0).$init(o1, i2);
        api.f2.L$g.SearchWithoutSuggestions = o0;
        o0 = api.f2.L$g.$allocate();
        o1 = "SearchWithSuggestions";
        i2 = 2;
        ((api.f2.L$g) o0).$init(o1, i2);
        api.f2.L$g.SearchWithSuggestions = o0;
        o0 = api.f2.L$g.$allocate();
        o1 = "InProgress";
        i2 = 3;
        ((api.f2.L$g) o0).$init(o1, i2);
        api.f2.L$g.InProgress = o0;
        o0 = api.f2.L$g.$values();
        api.f2.L$g.$VALUES = o0;
        o0 = api.m7.b.a(o0);
        api.f2.L$g.$ENTRIES = o0;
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
        o0 = api.f2.L$g.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lf2/L$g; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.f2.L$g.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.f2.L$g.class);
        return arg1;
    }

    /** values()[Lf2/L$g; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.f2.L$g.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.f2.L$g[].class);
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
