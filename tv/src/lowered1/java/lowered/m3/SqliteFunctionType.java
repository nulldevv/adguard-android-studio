package lowered.m3;

/** SqliteFunctionType.kt (m3.a) */
public final class SqliteFunctionType {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lm3/a; */
    public static Object[] $VALUES;
    /** Lm3/a; */
    public static Object Double$;
    /** Lm3/a; */
    public static Object Long$;
    /** Lm3/a; */
    public static Object StringUtf16;
    /** Lm3/a; */
    public static Object StringUtf8;

    /** $values()[Lm3/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.m3.SqliteFunctionType.Long;
        o1 = api.m3.SqliteFunctionType.Double;
        o2 = api.m3.SqliteFunctionType.StringUtf8;
        o3 = api.m3.SqliteFunctionType.StringUtf16;
        o0 = new api.m3.SqliteFunctionType[] {(api.m3.SqliteFunctionType) o0, (api.m3.SqliteFunctionType) o1, (api.m3.SqliteFunctionType) o2, (api.m3.SqliteFunctionType) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.m3.SqliteFunctionType.$allocate();
        o1 = "Long";
        i2 = 0;
        o2 = null;
        ((api.m3.SqliteFunctionType) o0).$init(o1, i2);
        api.m3.SqliteFunctionType.Long = o0;
        o0 = api.m3.SqliteFunctionType.$allocate();
        o1 = "Double";
        i2 = 1;
        ((api.m3.SqliteFunctionType) o0).$init(o1, i2);
        api.m3.SqliteFunctionType.Double = o0;
        o0 = api.m3.SqliteFunctionType.$allocate();
        o1 = "StringUtf8";
        i2 = 2;
        ((api.m3.SqliteFunctionType) o0).$init(o1, i2);
        api.m3.SqliteFunctionType.StringUtf8 = o0;
        o0 = api.m3.SqliteFunctionType.$allocate();
        o1 = "StringUtf16";
        i2 = 3;
        ((api.m3.SqliteFunctionType) o0).$init(o1, i2);
        api.m3.SqliteFunctionType.StringUtf16 = o0;
        o0 = api.m3.SqliteFunctionType.$values();
        api.m3.SqliteFunctionType.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.m3.SqliteFunctionType.$ENTRIES = o0;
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
        o0 = api.m3.SqliteFunctionType.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lm3/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m3.SqliteFunctionType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.m3.SqliteFunctionType.class);
        return arg1;
    }

    /** values()[Lm3/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.m3.SqliteFunctionType.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.m3.SqliteFunctionType[].class);
        return o0;
    }
}
