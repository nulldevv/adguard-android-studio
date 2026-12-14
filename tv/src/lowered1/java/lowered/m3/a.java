package lowered.m3;

/** m3.a */
public final class a {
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
        o0 = api.m3.a.Long;
        o1 = api.m3.a.Double;
        o2 = api.m3.a.StringUtf8;
        o3 = api.m3.a.StringUtf16;
        o0 = new api.m3.a[] {(api.m3.a) o0, (api.m3.a) o1, (api.m3.a) o2, (api.m3.a) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.m3.a.$allocate();
        o1 = "Long";
        i2 = 0;
        o2 = null;
        ((api.m3.a) o0).$init(o1, i2);
        api.m3.a.Long = o0;
        o0 = api.m3.a.$allocate();
        o1 = "Double";
        i2 = 1;
        ((api.m3.a) o0).$init(o1, i2);
        api.m3.a.Double = o0;
        o0 = api.m3.a.$allocate();
        o1 = "StringUtf8";
        i2 = 2;
        ((api.m3.a) o0).$init(o1, i2);
        api.m3.a.StringUtf8 = o0;
        o0 = api.m3.a.$allocate();
        o1 = "StringUtf16";
        i2 = 3;
        ((api.m3.a) o0).$init(o1, i2);
        api.m3.a.StringUtf16 = o0;
        o0 = api.m3.a.$values();
        api.m3.a.$VALUES = o0;
        o0 = api.u6.b.a(o0);
        api.m3.a.$ENTRIES = o0;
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
        o0 = api.m3.a.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lm3/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m3.a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.m3.a.class);
        return arg1;
    }

    /** values()[Lm3/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.m3.a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.m3.a[].class);
        return o0;
    }
}
