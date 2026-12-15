package lowered.P4;

/** GradientType.java (P4.g) */
public final class GradientType {
    /** [LP4/g; */
    public static Object[] $VALUES;
    /** LP4/g; */
    public static Object LINEAR;
    /** LP4/g; */
    public static Object RADIAL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.P4.GradientType.$allocate();
        o1 = "LINEAR";
        i2 = 0;
        o2 = null;
        ((api.P4.GradientType) o0).$init(o1, i2);
        api.P4.GradientType.LINEAR = o0;
        o1 = api.P4.GradientType.$allocate();
        o2 = "RADIAL";
        i3 = 1;
        ((api.P4.GradientType) o1).$init(o2, i3);
        api.P4.GradientType.RADIAL = o1;
        o0 = new api.P4.GradientType[] {(api.P4.GradientType) o0, (api.P4.GradientType) o1};
        api.P4.GradientType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LP4/g; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.P4.GradientType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.P4.GradientType.class);
        return arg1;
    }

    /** values()[LP4/g; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.P4.GradientType.$VALUES;
        o0 = ((api.arrays.api_P4_g$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.P4.GradientType[].class);
        return o0;
    }
}
