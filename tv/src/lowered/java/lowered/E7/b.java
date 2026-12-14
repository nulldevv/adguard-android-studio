package lowered.E7;

/** E7.b */
public final class b {
    /** [LE7/b; */
    public static Object[] $VALUES;
    /** LE7/b; */
    public static Object FUNCTION;
    /** LE7/b; */
    public static Object PROPERTY;
    /** LE7/b; */
    public static Object PROPERTY_GETTER;
    /** LE7/b; */
    public static Object PROPERTY_SETTER;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.E7.b.$allocate();
        o1 = "FUNCTION";
        i2 = 0;
        o2 = null;
        ((api.E7.b) o0).$init(o1, i2);
        api.E7.b.FUNCTION = o0;
        o1 = api.E7.b.$allocate();
        o2 = "PROPERTY";
        i3 = 1;
        ((api.E7.b) o1).$init(o2, i3);
        api.E7.b.PROPERTY = o1;
        o2 = api.E7.b.$allocate();
        o3 = "PROPERTY_GETTER";
        i4 = 2;
        ((api.E7.b) o2).$init(o3, i4);
        api.E7.b.PROPERTY_GETTER = o2;
        o3 = api.E7.b.$allocate();
        o4 = "PROPERTY_SETTER";
        i5 = 3;
        ((api.E7.b) o3).$init(o4, i5);
        api.E7.b.PROPERTY_SETTER = o3;
        o0 = new api.E7.b[] {(api.E7.b) o0, (api.E7.b) o1, (api.E7.b) o2, (api.E7.b) o3};
        api.E7.b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LE7/b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.E7.b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.E7.b.class);
        return arg1;
    }

    /** values()[LE7/b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.E7.b.$VALUES;
        o0 = ((api.arrays.api_E7_b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.E7.b[].class);
        return o0;
    }
}
