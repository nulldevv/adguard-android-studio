package lowered.b6;

/** b6.l$b */
public final class l$b {
    /** [Lb6/l$b; */
    public static Object[] $VALUES;
    /** Lb6/l$b; */
    public static Object CRUNCHY;
    /** Lb6/l$b; */
    public static Object LEGACY;
    /** Lb6/l$b; */
    public static Object RAW;
    /** Lb6/l$b; */
    public static Object TINK;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.b6.l$b.$allocate();
        o1 = "TINK";
        i2 = 0;
        o2 = null;
        ((api.b6.l$b) o0).$init(o1, i2);
        api.b6.l$b.TINK = o0;
        o1 = api.b6.l$b.$allocate();
        o2 = "LEGACY";
        i3 = 1;
        ((api.b6.l$b) o1).$init(o2, i3);
        api.b6.l$b.LEGACY = o1;
        o2 = api.b6.l$b.$allocate();
        o3 = "RAW";
        i4 = 2;
        ((api.b6.l$b) o2).$init(o3, i4);
        api.b6.l$b.RAW = o2;
        o3 = api.b6.l$b.$allocate();
        o4 = "CRUNCHY";
        i5 = 3;
        ((api.b6.l$b) o3).$init(o4, i5);
        api.b6.l$b.CRUNCHY = o3;
        o0 = new api.b6.l$b[] {(api.b6.l$b) o0, (api.b6.l$b) o1, (api.b6.l$b) o2, (api.b6.l$b) o3};
        api.b6.l$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lb6/l$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.b6.l$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.b6.l$b.class);
        return arg1;
    }

    /** values()[Lb6/l$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.b6.l$b.$VALUES;
        o0 = ((api.arrays.api_b6_l$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.b6.l$b[].class);
        return o0;
    }
}
