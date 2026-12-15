package lowered.V2;

/** RecentActivityViewModel.kt (V2.l$j) */
public final class RecentActivityViewModel$j {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LV2/l$j; */
    public static Object[] $VALUES;
    /** LV2/l$j; */
    public static Object Danger;
    /** LV2/l$j; */
    public static Object Default;
    /** LV2/l$j; */
    public static Object Good;
    /** LV2/l$j; */
    public static Object MinimalWarning;
    /** LV2/l$j; */
    public static Object Warning;
    public int backgroundId;

    /** $values()[LV2/l$j; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.V2.RecentActivityViewModel$j.Danger;
        o1 = api.V2.RecentActivityViewModel$j.Warning;
        o2 = api.V2.RecentActivityViewModel$j.MinimalWarning;
        o3 = api.V2.RecentActivityViewModel$j.Default;
        o4 = api.V2.RecentActivityViewModel$j.Good;
        o0 = new api.V2.RecentActivityViewModel$j[] {(api.V2.RecentActivityViewModel$j) o0, (api.V2.RecentActivityViewModel$j) o1, (api.V2.RecentActivityViewModel$j) o2, (api.V2.RecentActivityViewModel$j) o3, (api.V2.RecentActivityViewModel$j) o4};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.V2.RecentActivityViewModel$j.$allocate();
        i1 = 0;
        o1 = null;
        i2 = api.e.e.z3;
        o3 = "Danger";
        ((api.V2.RecentActivityViewModel$j) o0).$init(o3, i1, i2);
        api.V2.RecentActivityViewModel$j.Danger = o0;
        o0 = api.V2.RecentActivityViewModel$j.$allocate();
        i1 = 1;
        i2 = api.e.e.C3;
        o3 = "Warning";
        ((api.V2.RecentActivityViewModel$j) o0).$init(o3, i1, i2);
        api.V2.RecentActivityViewModel$j.Warning = o0;
        o0 = api.V2.RecentActivityViewModel$j.$allocate();
        i1 = 2;
        i2 = api.e.e.B3;
        o3 = "MinimalWarning";
        ((api.V2.RecentActivityViewModel$j) o0).$init(o3, i1, i2);
        api.V2.RecentActivityViewModel$j.MinimalWarning = o0;
        o0 = api.V2.RecentActivityViewModel$j.$allocate();
        i1 = 3;
        i2 = api.e.e.x3;
        o3 = "Default";
        ((api.V2.RecentActivityViewModel$j) o0).$init(o3, i1, i2);
        api.V2.RecentActivityViewModel$j.Default = o0;
        o0 = api.V2.RecentActivityViewModel$j.$allocate();
        i1 = 4;
        i2 = api.e.e.A3;
        o3 = "Good";
        ((api.V2.RecentActivityViewModel$j) o0).$init(o3, i1, i2);
        api.V2.RecentActivityViewModel$j.Good = o0;
        o0 = api.V2.RecentActivityViewModel$j.$values();
        api.V2.RecentActivityViewModel$j.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.V2.RecentActivityViewModel$j.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.V2.RecentActivityViewModel$j) self).backgroundId = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.V2.RecentActivityViewModel$j.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LV2/l$j; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.V2.RecentActivityViewModel$j.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.V2.RecentActivityViewModel$j.class);
        return arg1;
    }

    /** values()[LV2/l$j; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.V2.RecentActivityViewModel$j.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.V2.RecentActivityViewModel$j[].class);
        return o0;
    }

    /** getBackgroundId()I */
    public static int getBackgroundId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V2.RecentActivityViewModel$j) self).backgroundId;
        return i0;
    }
}
