package lowered.Q4;

/** Layer.java (Q4.e$b) */
public final class Layer$b {
    /** [LQ4/e$b; */
    public static Object[] $VALUES;
    /** LQ4/e$b; */
    public static Object ADD;
    /** LQ4/e$b; */
    public static Object INVERT;
    /** LQ4/e$b; */
    public static Object LUMA;
    /** LQ4/e$b; */
    public static Object LUMA_INVERTED;
    /** LQ4/e$b; */
    public static Object NONE;
    /** LQ4/e$b; */
    public static Object UNKNOWN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.Q4.Layer$b.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.Q4.Layer$b) o0).$init(o1, i2);
        api.Q4.Layer$b.NONE = o0;
        o1 = api.Q4.Layer$b.$allocate();
        o2 = "ADD";
        i3 = 1;
        ((api.Q4.Layer$b) o1).$init(o2, i3);
        api.Q4.Layer$b.ADD = o1;
        o2 = api.Q4.Layer$b.$allocate();
        o3 = "INVERT";
        i4 = 2;
        ((api.Q4.Layer$b) o2).$init(o3, i4);
        api.Q4.Layer$b.INVERT = o2;
        o3 = api.Q4.Layer$b.$allocate();
        o4 = "LUMA";
        i5 = 3;
        ((api.Q4.Layer$b) o3).$init(o4, i5);
        api.Q4.Layer$b.LUMA = o3;
        o4 = api.Q4.Layer$b.$allocate();
        o5 = "LUMA_INVERTED";
        i6 = 4;
        ((api.Q4.Layer$b) o4).$init(o5, i6);
        api.Q4.Layer$b.LUMA_INVERTED = o4;
        o5 = api.Q4.Layer$b.$allocate();
        o6 = "UNKNOWN";
        i7 = 5;
        ((api.Q4.Layer$b) o5).$init(o6, i7);
        api.Q4.Layer$b.UNKNOWN = o5;
        o0 = new api.Q4.Layer$b[] {(api.Q4.Layer$b) o0, (api.Q4.Layer$b) o1, (api.Q4.Layer$b) o2, (api.Q4.Layer$b) o3, (api.Q4.Layer$b) o4, (api.Q4.Layer$b) o5};
        api.Q4.Layer$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LQ4/e$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Q4.Layer$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.Q4.Layer$b.class);
        return arg1;
    }

    /** values()[LQ4/e$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.Q4.Layer$b.$VALUES;
        o0 = ((api.arrays.api_Q4_e$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.Q4.Layer$b[].class);
        return o0;
    }
}
