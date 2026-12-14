package lowered.u5;

/** u5.m */
public final class m {
    /** [Lu5/m; */
    public static Object[] $VALUES;
    /** Lu5/m; */
    public static Object FORCE_NONE;
    /** Lu5/m; */
    public static Object FORCE_RECTANGLE;
    /** Lu5/m; */
    public static Object FORCE_SQUARE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.u5.m.$allocate();
        o1 = "FORCE_NONE";
        i2 = 0;
        o2 = null;
        ((api.u5.m) o0).$init(o1, i2);
        api.u5.m.FORCE_NONE = o0;
        o1 = api.u5.m.$allocate();
        o2 = "FORCE_SQUARE";
        i3 = 1;
        ((api.u5.m) o1).$init(o2, i3);
        api.u5.m.FORCE_SQUARE = o1;
        o2 = api.u5.m.$allocate();
        o3 = "FORCE_RECTANGLE";
        i4 = 2;
        ((api.u5.m) o2).$init(o3, i4);
        api.u5.m.FORCE_RECTANGLE = o2;
        o0 = new api.u5.m[] {(api.u5.m) o0, (api.u5.m) o1, (api.u5.m) o2};
        api.u5.m.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lu5/m; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.u5.m.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.u5.m.class);
        return arg1;
    }

    /** values()[Lu5/m; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.u5.m.$VALUES;
        o0 = ((api.arrays.api_u5_m$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.u5.m[].class);
        return o0;
    }
}
