package lowered.z6;

/** ArrowOrientation.kt (z6.a) */
public final class ArrowOrientation {
    /** [Lz6/a; */
    public static Object[] $VALUES;
    /** Lz6/a; */
    public static Object BOTTOM;
    /** Lz6/a; */
    public static Object LEFT;
    /** Lz6/a; */
    public static Object RIGHT;
    /** Lz6/a; */
    public static Object TOP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.z6.ArrowOrientation.$allocate();
        o1 = "BOTTOM";
        i2 = 0;
        o2 = null;
        ((api.z6.ArrowOrientation) o0).$init(o1, i2);
        api.z6.ArrowOrientation.BOTTOM = o0;
        o1 = api.z6.ArrowOrientation.$allocate();
        o2 = "TOP";
        i3 = 1;
        ((api.z6.ArrowOrientation) o1).$init(o2, i3);
        api.z6.ArrowOrientation.TOP = o1;
        o2 = api.z6.ArrowOrientation.$allocate();
        o3 = "LEFT";
        i4 = 2;
        ((api.z6.ArrowOrientation) o2).$init(o3, i4);
        api.z6.ArrowOrientation.LEFT = o2;
        o3 = api.z6.ArrowOrientation.$allocate();
        o4 = "RIGHT";
        i5 = 3;
        ((api.z6.ArrowOrientation) o3).$init(o4, i5);
        api.z6.ArrowOrientation.RIGHT = o3;
        o0 = new api.z6.ArrowOrientation[] {(api.z6.ArrowOrientation) o0, (api.z6.ArrowOrientation) o1, (api.z6.ArrowOrientation) o2, (api.z6.ArrowOrientation) o3};
        api.z6.ArrowOrientation.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lz6/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.z6.ArrowOrientation.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.z6.ArrowOrientation.class);
        return arg1;
    }

    /** values()[Lz6/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.z6.ArrowOrientation.$VALUES;
        o0 = ((api.arrays.api_z6_a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.z6.ArrowOrientation[].class);
        return o0;
    }
}
