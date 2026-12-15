package lowered.X4;

/** KeyTemplate.java (X4.l$b) */
public final class KeyTemplate$b {
    /** [LX4/l$b; */
    public static Object[] $VALUES;
    /** LX4/l$b; */
    public static Object CRUNCHY;
    /** LX4/l$b; */
    public static Object LEGACY;
    /** LX4/l$b; */
    public static Object RAW;
    /** LX4/l$b; */
    public static Object TINK;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.X4.KeyTemplate$b.$allocate();
        o1 = "TINK";
        i2 = 0;
        o2 = null;
        ((api.X4.KeyTemplate$b) o0).$init(o1, i2);
        api.X4.KeyTemplate$b.TINK = o0;
        o1 = api.X4.KeyTemplate$b.$allocate();
        o2 = "LEGACY";
        i3 = 1;
        ((api.X4.KeyTemplate$b) o1).$init(o2, i3);
        api.X4.KeyTemplate$b.LEGACY = o1;
        o2 = api.X4.KeyTemplate$b.$allocate();
        o3 = "RAW";
        i4 = 2;
        ((api.X4.KeyTemplate$b) o2).$init(o3, i4);
        api.X4.KeyTemplate$b.RAW = o2;
        o3 = api.X4.KeyTemplate$b.$allocate();
        o4 = "CRUNCHY";
        i5 = 3;
        ((api.X4.KeyTemplate$b) o3).$init(o4, i5);
        api.X4.KeyTemplate$b.CRUNCHY = o3;
        o0 = new api.X4.KeyTemplate$b[] {(api.X4.KeyTemplate$b) o0, (api.X4.KeyTemplate$b) o1, (api.X4.KeyTemplate$b) o2, (api.X4.KeyTemplate$b) o3};
        api.X4.KeyTemplate$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LX4/l$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.X4.KeyTemplate$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.X4.KeyTemplate$b.class);
        return arg1;
    }

    /** values()[LX4/l$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.X4.KeyTemplate$b.$VALUES;
        o0 = ((api.arrays.api_X4_l$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.X4.KeyTemplate$b[].class);
        return o0;
    }
}
