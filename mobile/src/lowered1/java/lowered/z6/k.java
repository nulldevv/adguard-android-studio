package lowered.z6;

/** z6.k */
public final class k {
    /** [Lz6/k; */
    public static Object[] $VALUES;
    /** Lz6/k; */
    public static Object BOTTOM;
    /** Lz6/k; */
    public static Object END;
    /** Lz6/k; */
    public static Object LEFT;
    /** Lz6/k; */
    public static Object RIGHT;
    /** Lz6/k; */
    public static Object START;
    /** Lz6/k; */
    public static Object TOP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.z6.k.$allocate();
        o1 = "LEFT";
        i2 = 0;
        o2 = null;
        ((api.z6.k) o0).$init(o1, i2);
        api.z6.k.LEFT = o0;
        o1 = api.z6.k.$allocate();
        o2 = "RIGHT";
        i3 = 1;
        ((api.z6.k) o1).$init(o2, i3);
        api.z6.k.RIGHT = o1;
        o2 = api.z6.k.$allocate();
        o3 = "START";
        i4 = 2;
        ((api.z6.k) o2).$init(o3, i4);
        api.z6.k.START = o2;
        o3 = api.z6.k.$allocate();
        o4 = "END";
        i5 = 3;
        ((api.z6.k) o3).$init(o4, i5);
        api.z6.k.END = o3;
        o4 = api.z6.k.$allocate();
        o5 = "TOP";
        i6 = 4;
        ((api.z6.k) o4).$init(o5, i6);
        api.z6.k.TOP = o4;
        o5 = api.z6.k.$allocate();
        o6 = "BOTTOM";
        i7 = 5;
        ((api.z6.k) o5).$init(o6, i7);
        api.z6.k.BOTTOM = o5;
        o0 = new api.z6.k[] {(api.z6.k) o0, (api.z6.k) o1, (api.z6.k) o2, (api.z6.k) o3, (api.z6.k) o4, (api.z6.k) o5};
        api.z6.k.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lz6/k; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.z6.k.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.z6.k.class);
        return arg1;
    }

    /** values()[Lz6/k; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.z6.k.$VALUES;
        o0 = ((api.arrays.api_z6_k$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.z6.k[].class);
        return o0;
    }
}
