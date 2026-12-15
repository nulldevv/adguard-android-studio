package lowered.z6;

/** ArrowPositionRules.kt (z6.c) */
public final class ArrowPositionRules {
    /** [Lz6/c; */
    public static Object[] $VALUES;
    /** Lz6/c; */
    public static Object ALIGN_ANCHOR;
    /** Lz6/c; */
    public static Object ALIGN_BALLOON;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.z6.ArrowPositionRules.$allocate();
        o1 = "ALIGN_BALLOON";
        i2 = 0;
        o2 = null;
        ((api.z6.ArrowPositionRules) o0).$init(o1, i2);
        api.z6.ArrowPositionRules.ALIGN_BALLOON = o0;
        o1 = api.z6.ArrowPositionRules.$allocate();
        o2 = "ALIGN_ANCHOR";
        i3 = 1;
        ((api.z6.ArrowPositionRules) o1).$init(o2, i3);
        api.z6.ArrowPositionRules.ALIGN_ANCHOR = o1;
        o0 = new api.z6.ArrowPositionRules[] {(api.z6.ArrowPositionRules) o0, (api.z6.ArrowPositionRules) o1};
        api.z6.ArrowPositionRules.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lz6/c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.z6.ArrowPositionRules.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.z6.ArrowPositionRules.class);
        return arg1;
    }

    /** values()[Lz6/c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.z6.ArrowPositionRules.$VALUES;
        o0 = ((api.arrays.api_z6_c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.z6.ArrowPositionRules[].class);
        return o0;
    }
}
