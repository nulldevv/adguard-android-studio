package lowered.j4;

/** j4.a */
public final class a {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lj4/a; */
    public static Object[] $VALUES;
    /** Lj4/a; */
    public static Object Double$;
    /** Lj4/a; */
    public static Object Long$;
    /** Lj4/a; */
    public static Object StringUtf16;
    /** Lj4/a; */
    public static Object StringUtf8;

    /** $values()[Lj4/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.j4.a.Long;
        o1 = api.j4.a.Double;
        o2 = api.j4.a.StringUtf8;
        o3 = api.j4.a.StringUtf16;
        o0 = new api.j4.a[] {(api.j4.a) o0, (api.j4.a) o1, (api.j4.a) o2, (api.j4.a) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.j4.a.$allocate();
        o1 = "Long";
        i2 = 0;
        o2 = null;
        ((api.j4.a) o0).$init(o1, i2);
        api.j4.a.Long = o0;
        o0 = api.j4.a.$allocate();
        o1 = "Double";
        i2 = 1;
        ((api.j4.a) o0).$init(o1, i2);
        api.j4.a.Double = o0;
        o0 = api.j4.a.$allocate();
        o1 = "StringUtf8";
        i2 = 2;
        ((api.j4.a) o0).$init(o1, i2);
        api.j4.a.StringUtf8 = o0;
        o0 = api.j4.a.$allocate();
        o1 = "StringUtf16";
        i2 = 3;
        ((api.j4.a) o0).$init(o1, i2);
        api.j4.a.StringUtf16 = o0;
        o0 = api.j4.a.$values();
        api.j4.a.$VALUES = o0;
        o0 = api.m7.b.a(o0);
        api.j4.a.$ENTRIES = o0;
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
        o0 = api.j4.a.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lj4/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.j4.a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.j4.a.class);
        return arg1;
    }

    /** values()[Lj4/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.j4.a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.j4.a[].class);
        return o0;
    }
}
